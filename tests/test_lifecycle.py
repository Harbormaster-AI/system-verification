#!/usr/bin/env python3
"""Mock Docker and network calls to exercise the real shell lifecycle scripts."""
import json
import os
from pathlib import Path
import re
import subprocess
import sys
import tempfile
import unittest

ACTION = Path(__file__).resolve().parents[1] / ".github/actions/infrastructure/confluent"
DOCKER_MOCK = r'''
import json, os, sys
from pathlib import Path
args = sys.argv[1:]
state_file = Path(os.environ["MOCK_STATE"])
state = json.loads(state_file.read_text())
state["calls"].append(args)
def save():
    state_file.write_text(json.dumps(state))
def output(value=""):
    save()
    print(value)
    sys.exit(0)
def fail(message):
    save()
    print(message, file=sys.stderr)
    sys.exit(1)
def arg(opt):
    return args[args.index(opt)+1]
def selected(resources):
    label = arg("--filter").removeprefix("label=")
    return [name for name, info in resources.items() if info["label"] == label]
fault = os.environ.get("MOCK_FAULT")
if args[0] == "pull":
    if fault == "pull": fail("Cannot pull image")
    output("pulled")
if args[:2] == ["network","create"]:
    name = args[-1]
    state["networks"][name] = {"label": arg("--label")}
    output(name)
if args[0] == "run":
    name = arg("--name")
    image = args[-1]
    is_registry = "cp-schema-registry" in image
    if is_registry and fault == "registry":
        fail("Registry failed to start")
    binding = "127.0.0.1:45678" if is_registry else arg("--publish").removesuffix(":9092")
    state["containers"][name] = {"label": arg("--label"), "binding": binding, "image": image}
    output(name)
if args[0] == "port":
    name = args[1]
    if fault == "binding": output("0.0.0.0:45678")
    output(state["containers"][name]["binding"])
if args[0] == "exec":
    output("")
if args[0] == "ps":
    output("\n".join(selected(state["containers"])))
if args[0] == "logs":
    output("mock logs")
if args[0] == "rm":
    if fault == "cleanup": fail("daemon unavailable")
    state["containers"].pop(args[-1])
    output(args[-1])
if args[:2] == ["network","ls"]:
    output("\n".join(selected(state["networks"])))
if args[:2] == ["network","rm"]:
    if fault == "cleanup": fail("network in use")
    state["networks"].pop(args[-1])
    output(args[-1])
fail("Unexpected Docker call: " + repr(args))
'''

class LifecycleTest(unittest.TestCase):
    def setUp(self):
        self.temp = tempfile.TemporaryDirectory()
        self.addCleanup(self.temp.cleanup)
        self.root = Path(self.temp.name)
        self.state_path = self.root / "state.json"
        self.env_file = self.root / "github-env"
        self.output_file = self.root / "github-output"
        self.env_file.touch()
        self.output_file.touch()
        self.initial = {
            "containers": {"unrelated-container": {"label": "unrelated", "binding": "", "image": "unrelated"}},
            "networks": {"unrelated-network": {"label": "unrelated"}},
            "calls": [],
        }
        self.state_path.write_text(json.dumps(self.initial))
        self.write_executable("docker", f"#!{sys.executable}\n" + DOCKER_MOCK)
        self.write_executable("curl", "#!/bin/bash\nprintf '[]\\n'\n")
        # Only the real socket connection check is mocked. UUID/port allocation
        # and the JSON validation run in the real Python interpreter.
        self.write_executable("python3", f'#!/bin/bash\nif [[ "$#" == 2 && "$1" == "-" && "$2" =~ ^[0-9]+$ ]]; then\n cat >/dev/null; exit 0\nfi\nexec "{sys.executable}" "$@"\n')
        self.env = os.environ.copy()
        self.env.pop("HM_CONFLUENT_RESOURCE_ID", None)
        self.env.update(PATH=f"{self.root}:{self.env['PATH']}", MOCK_STATE=str(self.state_path),
                        GITHUB_ENV=str(self.env_file), GITHUB_OUTPUT=str(self.output_file),
                        HM_CONFLUENT_VERSION="7.9.0")

    def write_executable(self, name, content):
        f = self.root / name
        f.write_text(content)
        f.chmod(0o755)

    def state(self):
        return json.loads(self.state_path.read_text())

    def env_values(self):
        return dict(line.split("=", 1) for line in self.env_file.read_text().splitlines())

    def outputs(self):
        return dict(line.split("=", 1) for line in self.output_file.read_text().splitlines())

    def run_script(self, name, **env):
        return subprocess.run(["bash", str(ACTION/name)], env=self.env | env, text=True,
                              capture_output=True, timeout=15)

    def assert_no_owned_resources(self):
        state = self.state()
        self.assertEqual(state["containers"], self.initial["containers"])
        self.assertEqual(state["networks"], self.initial["networks"])

    def test_success_and_cleanup(self):
        p = self.run_script("start.sh")
        self.assertEqual(p.returncode, 0, p.stdout + p.stderr)
        outputs = self.outputs()
        self.assertEqual(set(outputs), {"bootstrapServers", "schemaRegistryUrl",
                         "dockerBootstrapServers", "dockerSchemaRegistryUrl", "networkName",
                         "kafkaImage", "schemaRegistryImage"})
        self.assertRegex(outputs["bootstrapServers"], r"^127\.0\.0\.1:[0-9]+$")
        self.assertEqual(outputs["dockerBootstrapServers"], "kafka:29092")
        self.assertEqual(outputs["schemaRegistryUrl"], "http://127.0.0.1:45678")
        self.assertEqual(outputs["dockerSchemaRegistryUrl"], "http://schema-registry:8081")
        self.assertEqual(outputs["kafkaImage"], "confluentinc/cp-kafka:7.9.0")
        self.assertEqual(outputs["schemaRegistryImage"], "confluentinc/cp-schema-registry:7.9.0")
        resource_id = self.env_values()["HM_CONFLUENT_RESOURCE_ID"]
        self.assertRegex(resource_id, r"^[a-f0-9]{32}$")
        self.assertEqual(outputs["networkName"], "hm-confluent-" + resource_id)
        calls = self.state()["calls"]
        kafka_run = next(c for c in calls if c[0] == "run" and "cp-kafka:" in c[-1])
        self.assertIn("KAFKA_ADVERTISED_LISTENERS=INTERNAL://kafka:29092,EXTERNAL://" +
                      outputs["bootstrapServers"], kafka_run)
        registry_run = next(c for c in calls if c[0] == "run" and "cp-schema-registry:" in c[-1])
        self.assertIn("SCHEMA_REGISTRY_KAFKASTORE_BOOTSTRAP_SERVERS=PLAINTEXT://kafka:29092",
                      registry_run)
        self.assertTrue(any(c[0] == "exec" and "kafka-topics" in c for c in calls))
        self.assertEqual(len(self.state()["containers"]), 3)
        p = self.run_script("cleanup.sh", HM_CONFLUENT_RESOURCE_ID=resource_id)
        self.assertEqual(p.returncode, 0, p.stdout + p.stderr)
        self.assert_no_owned_resources()
        # A second cleanup using the old ownership id must be harmless.
        self.assertEqual(self.run_script("cleanup.sh", HM_CONFLUENT_RESOURCE_ID=resource_id).returncode, 0)
        self.assert_no_owned_resources()

    def test_reject_floating_and_injection_like_versions(self):
        for version in ["latest", "7.9", "confluentinc/cp-kafka:7.9.0", "7.9.0\ninvalid"]:
            with self.subTest(version=version):
                self.assertNotEqual(self.run_script("start.sh", HM_CONFLUENT_VERSION=version).returncode, 0)
        self.assertEqual(self.state()["calls"], [])
        self.assert_no_owned_resources()

    def test_pull_failure_creates_nothing(self):
        self.assertNotEqual(self.run_script("start.sh", MOCK_FAULT="pull").returncode, 0)
        self.assertEqual(self.outputs(), {})
        self.assertEqual(self.env_values(), {})
        self.assert_no_owned_resources()

    def test_wrong_binding_rolls_back(self):
        p = self.run_script("start.sh", MOCK_FAULT="binding")
        self.assertNotEqual(p.returncode, 0)
        self.assertIn("unexpected host port binding", p.stdout)
        self.assert_no_owned_resources()
        self.assertEqual(self.outputs(), {})

    def test_registry_failure_rolls_back(self):
        p = self.run_script("start.sh", MOCK_FAULT="registry")
        self.assertNotEqual(p.returncode, 0)
        self.assertIn("Registry failed", p.stderr)
        self.assert_no_owned_resources()
        self.assertEqual(self.outputs(), {})

    def test_cleanup_failure_is_reported_and_retriable(self):
        self.assertEqual(self.run_script("start.sh").returncode, 0)
        resource_id = self.env_values()["HM_CONFLUENT_RESOURCE_ID"]
        p = self.run_script("cleanup.sh", HM_CONFLUENT_RESOURCE_ID=resource_id, MOCK_FAULT="cleanup")
        self.assertNotEqual(p.returncode, 0)
        self.assertIn("Confluent cleanup failed", p.stdout)
        self.assertEqual(self.env_values()["HM_CONFLUENT_RESOURCE_ID"], resource_id)
        self.assertEqual(self.run_script("cleanup.sh", HM_CONFLUENT_RESOURCE_ID=resource_id).returncode, 0)
        self.assert_no_owned_resources()

    def test_cleanup_without_id_is_noop_but_invalid_id_fails(self):
        self.assertEqual(self.run_script("cleanup.sh").returncode, 0)
        self.assertNotEqual(self.run_script("cleanup.sh", HM_CONFLUENT_RESOURCE_ID="unrelated").returncode, 0)
        self.assertEqual(self.state()["calls"], [])
        self.assert_no_owned_resources()

    def test_existing_id_prevents_overlapping_stack(self):
        p = self.run_script("start.sh", HM_CONFLUENT_RESOURCE_ID="a"*32)
        self.assertNotEqual(p.returncode, 0)
        self.assertEqual(self.state()["calls"], [])

if __name__ == "__main__":
    unittest.main(verbosity=2)
