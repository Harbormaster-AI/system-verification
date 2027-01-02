"""Exercise Redis lifecycle scripts with fake Docker and a local RESP test double."""
import json
import os
from pathlib import Path
import re
import socketserver
import subprocess
import sys
import tempfile
import threading
import unittest

ACTION = Path(__file__).resolve().parents[1] / ".github/actions/infrastructure/redis"
ID = "c" * 64
DOCKER = r'''
import json, os, sys
from pathlib import Path
p = Path(os.environ["MOCK_STATE"])
state = json.loads(p.read_text())
args = sys.argv[1:]
state["calls"].append(args)
fault = os.environ.get("MOCK_FAULT", "")
def end(out="", code=0):
    p.write_text(json.dumps(state))
    print(out)
    sys.exit(code)
def value(flag):
    return args[args.index(flag)+1]
def selected(key):
    label = value("--filter").removeprefix("label=")
    return "\n".join(k for k,v in state[key].items() if v["label"] == label)
if args[0] == "pull":
    end("mock pulled", 1 if fault == "pull" else 0)
if args[:2] == ["image","inspect"]:
    end(json.dumps(["not-redis"] if fault == "command" else
                   ["redis-server", "/etc/redis/redis-full.conf", "--loadmodule", "/module with space.so"]))
if args[:2] == ["network","create"]:
    state["networks"][args[-1]] = {"label":value("--label")}
    end(args[-1])
if args[0] == "run":
    if fault == "start": end("mock start failed", 1)
    state["containers"]["c"*64] = {"label":value("--label"), "password":value("--requirepass")}
    end("c"*64)
if args[0] == "port":
    end(("0.0.0.0:" if fault == "binding" else "127.0.0.1:") + os.environ["MOCK_PORT"])
if args[0] == "ps":
    end(selected("containers"))
if args[:2] == ["network","ls"]:
    end(selected("networks"))
if args[0] == "logs":
    end("mock logs")
if args[0] == "rm":
    if fault == "cleanup": end("cleanup failed",1)
    state["containers"].pop(args[-1])
    end(args[-1])
if args[:2] == ["network","rm"]:
    if fault == "cleanup": end("cleanup failed",1)
    state["networks"].pop(args[-1])
    end(args[-1])
end("Unexpected Docker call",1)
'''

def bulk(value):
    value = value.encode() if isinstance(value, str) else value
    return b"$%d\r\n" % len(value) + value + b"\r\n"

def array(*values):
    return b"*%d\r\n" % len(values) + b"".join(
        b":%d\r\n" % v if isinstance(v, int) else bulk(v) for v in values
    )

class RedisStub(socketserver.StreamRequestHandler):
    def handle(self):
        authorized = False
        while True:
            line = self.rfile.readline()
            if not line:
                return
            if not line.startswith(b"*"):
                return
            args = []
            for _ in range(int(line[1:])):
                length = int(self.rfile.readline()[1:])
                args.append(self.rfile.read(length).decode())
                self.rfile.read(2)
            command = args[0]
            s = self.server
            s.commands.append(command)
            if command == "AUTH":
                expected = json.loads(s.state.read_text())["containers"][ID]["password"]
                authorized = args[1] == expected
                reply = b"+OK\r\n" if authorized else b"-ERR auth\r\n"
            elif not authorized:
                reply = b"-NOAUTH authentication required\r\n"
            elif command == "PING":
                reply = b"+PONG\r\n"
            elif command == "FT.CREATE":
                if s.fault == "search":
                    reply = b"-ERR unknown command\r\n"
                else:
                    s.index = args[1]
                    reply = b"+OK\r\n"
            elif command == "JSON.SET":
                s.doc = args[1]
                reply = b"+OK\r\n"
            elif command == "JSON.GET":
                reply = bulk('["wrong"]' if s.fault == "json" else '["ready"]')
            elif command == "FT.SEARCH":
                reply = array(1, s.doc)
            elif command == "FT.DROPINDEX":
                s.index = None
                reply = b"+OK\r\n"
            elif command == "DEL":
                s.doc = None
                reply = b":1\r\n"
            elif command == "EXISTS":
                reply = b":0\r\n"
            elif command == "FT._LIST":
                reply = array(*([s.index] if s.index else []))
            else:
                reply = b"-ERR unexpected\r\n"
            self.wfile.write(reply)
            self.wfile.flush()

class TestLifecycle(unittest.TestCase):
    def setUp(self):
        tmp = tempfile.TemporaryDirectory()
        self.addCleanup(tmp.cleanup)
        self.root = Path(tmp.name)
        self.state_path = self.root / "state"
        self.initial = {"containers":{"unrelated":{"label":"other"}},
                        "networks":{"unrelated":{"label":"other"}},"calls":[]}
        self.state_path.write_text(json.dumps(self.initial))
        self.env_file = self.root/"env"
        self.out_file = self.root/"out"
        self.env_file.touch()
        self.out_file.touch()
        docker = self.root/"docker"
        docker.write_text("#!"+sys.executable+"\n"+DOCKER)
        docker.chmod(0o755)
        self.server = socketserver.ThreadingTCPServer(("127.0.0.1",0), RedisStub)
        self.server.daemon_threads = True
        self.server.state = self.state_path
        self.server.commands = []
        self.server.fault = ""
        self.server.doc = None
        self.server.index = None
        threading.Thread(target=self.server.serve_forever,daemon=True).start()
        self.addCleanup(self.server.server_close)
        self.addCleanup(self.server.shutdown)
        self.env = os.environ.copy()
        self.env.pop("HM_REDIS_RESOURCE_ID",None)
        self.env.pop("HM_REDIS_PASSWORD",None)
        self.env.update(PATH=str(self.root)+":"+self.env["PATH"], HM_REDIS_VERSION="8.0.0",
                        MOCK_STATE=str(self.state_path), MOCK_PORT=str(self.server.server_address[1]),
                        GITHUB_ENV=str(self.env_file), GITHUB_OUTPUT=str(self.out_file))
    def run_script(self, name, **overrides):
        return subprocess.run(["bash",str(ACTION/name)], env=self.env|overrides, capture_output=True,
                              text=True,timeout=10)
    def state(self):
        return json.loads(self.state_path.read_text())
    def env_values(self):
        return dict(s.split("=",1) for s in self.env_file.read_text().splitlines())
    def outputs(self):
        return dict(s.split("=",1) for s in self.out_file.read_text().splitlines())
    def clean(self):
        self.assertEqual(self.state()["containers"],self.initial["containers"])
        self.assertEqual(self.state()["networks"],self.initial["networks"])
    def test_success(self):
        p=self.run_script("start.sh")
        self.assertEqual(p.returncode,0)
        outputs=self.outputs()
        env=self.env_values()
        self.assertEqual(outputs["host"],"127.0.0.1")
        self.assertEqual(outputs["port"],str(self.server.server_address[1]))
        self.assertEqual(outputs["dockerHost"],"redis")
        self.assertEqual(outputs["dockerPort"],"6379")
        self.assertEqual(outputs["redisImage"],"redis:8.0.0")
        self.assertEqual(outputs["containerId"],ID)
        self.assertEqual(outputs["networkName"],"hm-redis-"+env["HM_REDIS_RESOURCE_ID"])
        self.assertRegex(env["HM_REDIS_PASSWORD"],r"^[a-f0-9]{64}$")
        self.assertNotIn(env["HM_REDIS_PASSWORD"],self.out_file.read_text())
        self.assertIsNone(self.server.doc)
        self.assertIsNone(self.server.index)
        self.assertEqual(self.server.commands,["AUTH","PING","FT.CREATE","JSON.SET","JSON.GET","FT.SEARCH","FT.DROPINDEX","DEL","EXISTS","FT._LIST"])
        launch=next(cmd for cmd in self.state()["calls"] if cmd[0]=="run")
        self.assertIn("/etc/redis/redis-full.conf",launch)
        self.assertIn("/module with space.so",launch)
        self.assertIn("127.0.0.1::6379",launch)
        self.assertEqual(self.run_script("cleanup.sh",**env).returncode,0)
        self.clean()
        self.assertEqual(self.run_script("cleanup.sh",**env).returncode,0)
        self.clean()
    def test_invalid_versions(self):
        for v in ("latest","8","7.4.0","8.0","redis:8.0.0","8.0.0\ninvalid"):
            self.assertNotEqual(self.run_script("start.sh",HM_REDIS_VERSION=v).returncode,0)
        self.assertEqual(self.state()["calls"],[])
    def test_pull_failure(self):
        self.assertNotEqual(self.run_script("start.sh",MOCK_FAULT="pull").returncode,0)
        self.clean()
        self.assertEqual(self.outputs(),{})
    def test_unexpected_image_command(self):
        self.assertNotEqual(self.run_script("start.sh",MOCK_FAULT="command").returncode,0)
        self.clean()
    def test_start_failure(self):
        self.assertNotEqual(self.run_script("start.sh",MOCK_FAULT="start").returncode,0)
        self.clean()
    def test_non_loopback(self):
        self.assertNotEqual(self.run_script("start.sh",MOCK_FAULT="binding").returncode,0)
        self.clean()
    def test_search_not_available(self):
        self.server.fault="search"
        self.assertNotEqual(self.run_script("start.sh").returncode,0)
        self.clean()
        self.assertEqual(self.outputs(),{})
    def test_wrong_json(self):
        self.server.fault="json"
        self.assertNotEqual(self.run_script("start.sh").returncode,0)
        self.clean()
        self.assertEqual(self.outputs(),{})
    def test_cleanup_failure_retriable(self):
        self.assertEqual(self.run_script("start.sh").returncode,0)
        env=self.env_values()
        self.assertNotEqual(self.run_script("cleanup.sh",MOCK_FAULT="cleanup",**env).returncode,0)
        self.assertEqual(self.env_values()["HM_REDIS_RESOURCE_ID"],env["HM_REDIS_RESOURCE_ID"])
        self.assertEqual(self.run_script("cleanup.sh",**env).returncode,0)
        self.clean()
    def test_invalid_cleanup_id(self):
        self.assertEqual(self.run_script("cleanup.sh").returncode,0)
        self.assertNotEqual(self.run_script("cleanup.sh",HM_REDIS_RESOURCE_ID="unrelated").returncode,0)
        self.clean()

if __name__=="__main__":
    unittest.main(verbosity=2)
