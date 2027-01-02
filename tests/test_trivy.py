"""Local workflow/action tests using a simulated Trivy CLI. Requires PyYAML."""
import os
from pathlib import Path
import subprocess
import tempfile
import unittest
import yaml

ROOT = Path(__file__).resolve().parents[1]
ACTION = ROOT / ".github/actions/security/trivy"
WORKFLOW = ROOT / ".github/workflows/spring-prebuild-verification.yml"
MOCK = r"""#!/usr/bin/env python3
import os, sys
from pathlib import Path
args = sys.argv[1:]
if args == ["--version"]:
    print("Version: " + os.environ.get("MOCK_VERSION","0.77.0"))
    sys.exit(0)
with open(os.environ["MOCK_LOG"],"a") as f:
    f.write(" ".join(args)+"\n")
if args[0] == "fs":
    print("mock vulnerability scan")
    sys.exit(int(os.environ.get("MOCK_SCAN_EXIT","0")))
assert args[0]=="image"
assert "--skip-db-update=false" in args or "--skip-java-db-update=false" in args
if os.environ.get("MOCK_DB_FAIL")=="true":
    sys.exit(1)
cache=Path(os.environ["TRIVY_CACHE_DIR"])
java = "--download-java-db-only" in args
d=cache/("java-db" if java else "db")
d.mkdir(parents=True,exist_ok=True)
file=d/("trivy-java.db" if java else "trivy.db")
if os.environ.get("MOCK_NO_DB")!="true":
    # A warm mock reports success without changing the cached data.
    if not file.exists():
        file.write_bytes(b"mock database")
    (d/"metadata.json").write_text("{}")
"""
def outputs(path):
    result={}
    lines=iter(path.read_text().splitlines())
    for line in lines:
        if "<<" in line:
            key,delimiter=line.split("<<",1)
            values=[]
            for part in lines:
                if part==delimiter: break
                values.append(part)
            result[key]="\n".join(values)
        elif "=" in line:
            key,value=line.split("=",1)
            result[key]=value
    return result

class Tests(unittest.TestCase):
    def setUp(self):
        temp=tempfile.TemporaryDirectory()
        self.addCleanup(temp.cleanup)
        self.root=Path(temp.name)
        self.bin=self.root/"bin"
        self.bin.mkdir()
        for name,code in (("trivy",MOCK),("sleep","#!/bin/sh\nexit 0\n")):
            p=self.bin/name
            p.write_text(code)
            p.chmod(0o755)
        self.files={key:self.root/key for key in ("GITHUB_ENV","GITHUB_PATH","GITHUB_OUTPUT","MOCK_LOG")}
        for p in self.files.values(): p.touch()
        self.temp=self.root/"runner_temp"
        self.temp.mkdir()
        self.home=self.root/"home"
        self.home.mkdir()
        self.env=os.environ|{
            key:str(p) for key,p in self.files.items()
        } | dict(HOME=str(self.home),RUNNER_TEMP=str(self.temp),RUNNER_NAME="runner1",
                 PATH=str(self.bin)+":"+os.environ["PATH"],HM_TRIVY_VERSION="v0.77.0",
                 HM_TRIVY_JAVA_DB="false",HM_TRIVY_RUNNER_ENV="self-hosted",
                 HM_TRIVY_RUNNER_OS="Linux",HM_TRIVY_RUNNER_ARCH="X64")
    def run_script(self, name, **env):
        return subprocess.run(["bash",str(ACTION/name)],env=self.env|env,cwd=self.root,
                              capture_output=True,text=True,timeout=15)
    def prepare(self, **env):
        self.files["GITHUB_OUTPUT"].write_text("")
        p=self.run_script("prepare.sh",**env)
        self.assertEqual(p.returncode,0,p.stdout+p.stderr)
        return outputs(self.files["GITHUB_OUTPUT"])
    def test_matching_self_hosted_binary(self):
        out=self.prepare()
        self.assertEqual(out["installed"],"true")
        self.assertTrue(out["cache-dir"].startswith(str(self.home)))
        self.assertEqual(outputs(self.files["GITHUB_ENV"])["TRIVY_SKIP_DB_UPDATE"],"false")
    def test_version_mismatch(self):
        out=self.prepare(MOCK_VERSION="0.76.2")
        self.assertEqual(out["installed"],"false")
    def test_hosted_cache(self):
        out=self.prepare(HM_TRIVY_RUNNER_ENV="github-hosted")
        self.assertTrue(out["cache-dir"].startswith(str(self.temp)))
        self.assertIn("X64-v0.77.0-java-false-",out["cache-key"])
        self.assertEqual(out["cache-paths"],out["cache-dir"]+"/db")
    def test_runner_cache_isolation(self):
        first=self.prepare()
        second=self.prepare(RUNNER_NAME="runner2")
        self.assertNotEqual(first["cache-dir"],second["cache-dir"])
    def test_invalid_input(self):
        for env in ({"HM_TRIVY_VERSION":"latest"},{"HM_TRIVY_RUNNER_OS":"Windows"},
                    {"HM_TRIVY_RUNNER_ENV":"unknown"},{"HM_TRIVY_JAVA_DB":"yes"}):
            self.assertNotEqual(self.run_script("prepare.sh",**env).returncode,0)
    def test_persist_and_reuse_binary(self):
        out=self.prepare()
        p=self.run_script("verify-install.sh",HM_TRIVY_TOOL_DIR=out["tool-dir"])
        self.assertEqual(p.returncode,0,p.stdout+p.stderr)
        self.assertTrue((Path(out["tool-dir"])/"trivy").is_file())
        (self.bin/"trivy").unlink()
        out=self.prepare()
        self.assertEqual(out["installed"],"true")
        self.assertIn(out["tool-dir"],self.files["GITHUB_PATH"].read_text())
    def test_verify_wrong_version_fails(self):
        out=self.prepare()
        p=self.run_script("verify-install.sh",HM_TRIVY_TOOL_DIR=out["tool-dir"],MOCK_VERSION="0.70.0")
        self.assertNotEqual(p.returncode,0)
    def test_database_cold_warm(self):
        out=self.prepare()
        for _ in range(2):
            p=self.run_script("ensure-db.sh",TRIVY_CACHE_DIR=out["cache-dir"])
            self.assertEqual(p.returncode,0,p.stdout+p.stderr)
        self.assertTrue((Path(out["cache-dir"])/"db/trivy.db").is_file())
        self.assertNotIn("--download-java-db-only",self.files["MOCK_LOG"].read_text())
    def test_optional_java(self):
        out=self.prepare(HM_TRIVY_JAVA_DB="true")
        self.assertIn("/java-db",out["cache-paths"])
        p=self.run_script("ensure-db.sh",TRIVY_CACHE_DIR=out["cache-dir"],HM_TRIVY_JAVA_DB="true")
        self.assertEqual(p.returncode,0,p.stdout+p.stderr)
        self.assertTrue((Path(out["cache-dir"])/"java-db/trivy-java.db").is_file())
    def test_missing_database(self):
        out=self.prepare()
        p=self.run_script("ensure-db.sh",TRIVY_CACHE_DIR=out["cache-dir"],MOCK_NO_DB="true")
        self.assertNotEqual(p.returncode,0)
        self.assertEqual(self.files["MOCK_LOG"].read_text().count("--download-db-only"),3)
    def test_download_failure_blocks(self):
        out=self.prepare()
        p=self.run_script("ensure-db.sh",TRIVY_CACHE_DIR=out["cache-dir"],MOCK_DB_FAIL="true")
        self.assertNotEqual(p.returncode,0)
        self.assertEqual(self.files["MOCK_LOG"].read_text().count("--download-db-only"),3)
    def test_scan_preserves_reporting(self):
        workflow=yaml.safe_load(WORKFLOW.read_text())
        steps=workflow["jobs"]["pre-build-verification"]["steps"]
        scan=next(s["run"] for s in steps if s.get("name")=="Security Check")
        report=self.root/".github/actions/common"
        report.mkdir(parents=True)
        (report/"report.sh").write_text('post_fail() { echo "FAILED $*"; }\npost_pass() { echo "PASSED $*"; }\npost_terminate_prebuild() { echo "TERMINATED"; }\n')
        for status in ("0","1"):
            p=subprocess.run(["bash","--noprofile","--norc","-eo","pipefail","-c",scan],cwd=self.root,
                env=self.env|dict(APP_DIR=".",GITHUB_WORKSPACE=str(self.root),TRIVY_CACHE_DIR=str(self.temp),MOCK_SCAN_EXIT=status),
                capture_output=True,text=True,timeout=15)
            if status=="0":
                self.assertEqual(p.returncode,0,p.stdout+p.stderr)
                self.assertIn("PASSED PRE_BUILD DEPENDENCY_SECURITY 30",p.stdout)
            else:
                self.assertNotEqual(p.returncode,0)
                self.assertIn("FAILED PRE_BUILD SECURITY_SCAN 0",p.stdout)
                self.assertNotIn("PASSED",p.stdout)
    def test_composite_hosted_only_remote_cache(self):
        data=yaml.safe_load((ACTION/"action.yml").read_text())
        steps=data["runs"]["steps"]
        for name in ("Restore Trivy databases on GitHub-hosted runners","Save Trivy databases on GitHub-hosted runners"):
            step=next(s for s in steps if s["name"]==name)
            self.assertIn("runner.environment == 'github-hosted'",step["if"])
if __name__=="__main__":
    unittest.main(verbosity=2)
