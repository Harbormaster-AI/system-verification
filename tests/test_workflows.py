"""Execute the new dispatch, Redis setup, index evidence and Docker launch steps.
Docker is mocked: these are workflow logic tests, not live service certification.
Requires PyYAML.
"""
import json
import os
from pathlib import Path
import subprocess
import tempfile
import unittest
import yaml

WORKFLOWS = Path(__file__).resolve().parents[1] / ".github/workflows"
PASS = "b" * 64
RID = "a" * 32
CID = "c" * 64
CRID = "d" * 32
DOCKER = r"""#!/usr/bin/env python3
import json, os, sys
args = sys.argv[1:]
with open(os.environ["DOCKER_LOG"],"a") as log:
    log.write(json.dumps(args)+"\n")
if args[0] == "version":
    print(os.environ.get("API_VERSION","1.47 1.47"))
elif args[0] == "create":
    print("c"*64)
elif args[0] == "port":
    print("127.0.0.1:12345")
elif args[0] in ("start","logs"):
    pass
elif args[0] == "exec":
    assert os.environ["REDISCLI_AUTH"] == "b"*64
    assert args[1:7] == ["--env","REDISCLI_AUTH","c"*64,"redis-cli","-2","-e"]
    mode=os.environ.get("INDEX_MODE","json")
    if mode == "error": sys.exit(1)
    if "FT._LIST" in args:
        if mode=="empty": pass
        elif mode=="probe": print("hm-redis-probe-test")
        else: print("app-index")
    elif "FT.INFO" in args:
        if mode=="info_error": sys.exit(1)
        print("index_definition\nkey_type\n"+("HASH" if mode=="hash" else "JSON"))
    else: sys.exit(1)
else:
    sys.exit(1)
"""

def get_step(file, name):
    data = yaml.safe_load((WORKFLOWS/file).read_text())
    return next(step for job in data["jobs"].values() for step in job.get("steps",[]) if step.get("name")==name)["run"]

class WorkflowTests(unittest.TestCase):
    def setUp(self):
        temp = tempfile.TemporaryDirectory()
        self.addCleanup(temp.cleanup)
        self.root = Path(temp.name)
        self.ef = self.root/"env"
        self.log = self.root/"docker.log"
        self.ef.touch()
        self.log.touch()
        common = self.root/".github/actions/common"
        common.mkdir(parents=True)
        (common/"report.sh").write_text('post_pass() { echo "PASS $*"; }\npost_fail() { echo "FAIL $*"; }\n'+"\n".join(f"post_terminate_{tier}() {{ :; }}" for tier in ("build","runtime","delivery")))
        docker=self.root/"docker"
        docker.write_text(DOCKER)
        docker.chmod(0o755)
        self.env = os.environ | dict(PATH=str(self.root)+":"+os.environ["PATH"],GITHUB_ENV=str(self.ef),
            DOCKER_LOG=str(self.log),HM_REDIS_PASSWORD=PASS,HM_REDIS_RESOURCE_ID=RID,REDIS_CONTAINER=CID,
            REDIS_IMAGE="redis:8.0.0",REDIS_HOST="127.0.0.1",REDIS_PORT="32123",
            HM_DATABASE_TYPE="redis",HM_MESSAGING_TYPE="",HM_REDIS_NETWORK_NAME="hm-redis-"+RID,
            SPRING_DATA_REDIS_HOST="redis",SPRING_DATA_REDIS_PORT="6379",SPRING_DATA_REDIS_USERNAME="default",
            SPRING_DATA_REDIS_PASSWORD=PASS,HM_CONFLUENT_RESOURCE_ID=CRID,
            HM_CONFLUENT_NETWORK_NAME="hm-confluent-"+CRID,HM_CONFLUENT_KAFKA_ENDPOINT="kafka:29092",
            HM_CONFLUENT_SCHEMA_REGISTRY_URL="http://schema-registry:8081",CERTIFICATION_IDENTIFIER="test",
            IMAGE_REF="test-image",HM_APP_CONTAINER_ID="")
    def run_step(self,file,name,**env):
        self.ef.write_text("")
        self.log.write_text("")
        return subprocess.run(["bash","--noprofile","--norc","-eo","pipefail","-c",get_step(file,name)],
                              cwd=self.root,env=self.env|env,text=True,capture_output=True,timeout=15)
    def verify_options(self,**options):
        event = self.root/"event.json"
        base=dict(technology="springboot",branch="main",gitHubToken="test",certificationIdentifier="c",appName="test",languageVersion="21")
        event.write_text(json.dumps({"inputs":{"verificationOptions":json.dumps(base|options)}}))
        return self.run_step("verify.yml","Validate JSON verification request",GITHUB_EVENT_PATH=str(event))
    def test_legacy_dispatch(self):
        for options in ({},{'databaseType':'mysql'},{'databaseType':'mongodb','databaseVersion':'8.0'},{'databaseType':'neo4j','databaseVersion':'5.26'},{'databaseType':'none','messagingType':'confluent','messagingVersion':'8.0.0'}):
            with self.subTest(options=options):
                p=self.verify_options(**options)
                self.assertEqual(p.returncode,0,p.stderr)
    def test_redis_dispatch(self):
        for extra in ({},{'messagingType':'confluent','messagingVersion':'8.0.0'}):
            p=self.verify_options(databaseType='redis',databaseVersion='8.0.0',**extra)
            self.assertEqual(p.returncode,0,p.stderr)
    def test_invalid_redis_options(self):
        for extra in ({'databaseVersion':'latest'},{'databaseVersion':'7.4.0'},{'databaseVersion':''},{'databaseVersion':'redis:8.0.0'},{'technology':'angular'},{'databaseType':'Redis'}):
            p=self.verify_options(**({'databaseType':'redis','databaseVersion':'8.0.0'}|extra))
            self.assertNotEqual(p.returncode,0)
    def test_runner_configuration(self):
        for tier in ("BUILD","RUNTIME"):
            file="spring-"+tier.lower()+"-verification.yml"
            p=self.run_step(file,"Configure Redis for "+tier)
            self.assertEqual(p.returncode,0,p.stderr)
            self.assertIn("SPRING_DATA_REDIS_HOST=127.0.0.1",self.ef.read_text())
            self.assertIn("SPRING_DATA_REDIS_PORT=32123",self.ef.read_text())
            self.assertIn("SPRING_DATA_REDIS_PASSWORD="+PASS,self.ef.read_text())
            self.assertNotIn(PASS,p.stdout+p.stderr)
            p=self.run_step(file,"Configure Redis for "+tier,REDIS_HOST="wrong")
            self.assertNotEqual(p.returncode,0)
    def test_delivery_configuration(self):
        p=self.run_step("delivery-verification.yml","Configure Redis for Docker",REDIS_HOST="redis",REDIS_PORT="6379",REDIS_NETWORK="hm-redis-"+RID)
        self.assertEqual(p.returncode,0,p.stderr)
        self.assertIn("HM_REDIS_NETWORK_NAME=hm-redis-"+RID,self.ef.read_text())
        self.assertIn("SPRING_DATA_REDIS_HOST=redis",self.ef.read_text())
        p=self.run_step("delivery-verification.yml","Configure Redis for Docker",REDIS_HOST="redis",REDIS_PORT="6379",REDIS_NETWORK="unrelated")
        self.assertNotEqual(p.returncode,0)
    def test_json_index_evidence(self):
        for mode in ("json","hash","empty","probe","error","info_error"):
            with self.subTest(mode=mode):
                p=self.run_step("spring-build-verification.yml","Verify Redis Application Index Evidence",INDEX_MODE=mode)
                self.assertEqual(p.returncode==0,mode=="json",p.stdout+p.stderr)
                self.assertNotIn(PASS,p.stdout+p.stderr)
    def launch(self,**env):
        p=self.run_step("delivery-verification.yml","Run Docker Container",**env)
        args=[json.loads(line) for line in self.log.read_text().splitlines()]
        create=next((a for a in args if a[0]=="create"),[])
        return p,create
    def test_redis_docker_launch(self):
        p,cmd=self.launch()
        self.assertEqual(p.returncode,0,p.stdout+p.stderr)
        self.assertIn("hm-redis-"+RID,cmd)
        self.assertIn("SPRING_DATA_REDIS_PASSWORD",cmd)
        self.assertNotIn(PASS," ".join(cmd))
        self.assertNotIn("jdbc:mysql"," ".join(cmd))
        self.assertEqual(cmd.count("--network"),1)
    def test_redis_confluent_docker_launch(self):
        p,cmd=self.launch(HM_MESSAGING_TYPE="confluent")
        self.assertEqual(p.returncode,0,p.stdout+p.stderr)
        self.assertIn("hm-redis-"+RID,cmd)
        self.assertIn("hm-confluent-"+CRID,cmd)
        self.assertEqual(cmd.count("--network"),2)
        self.assertIn("SPRING_KAFKA_BOOTSTRAP_SERVERS=kafka:29092",cmd)
    def test_old_docker_fails_before_create(self):
        p,cmd=self.launch(HM_MESSAGING_TYPE="confluent",API_VERSION="1.43 1.47")
        self.assertNotEqual(p.returncode,0)
        self.assertEqual(cmd,[])
    def test_legacy_docker_launch(self):
        for db,msg in (("mysql",""),("none","confluent"),("none","")):
            with self.subTest(db=db,msg=msg):
                p,cmd=self.launch(HM_DATABASE_TYPE=db,HM_MESSAGING_TYPE=msg)
                self.assertEqual(p.returncode,0,p.stdout+p.stderr)
                self.assertNotIn("SPRING_DATA_REDIS_PASSWORD",cmd)
                self.assertEqual("jdbc:mysql" in " ".join(cmd),db=="mysql")
                self.assertEqual("hm-confluent-"+CRID in cmd,msg=="confluent")
if __name__=="__main__":
    unittest.main(verbosity=2)
