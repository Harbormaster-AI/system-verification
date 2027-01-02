"""Dependency-free RESP2 readiness and capability probe for the ephemeral Redis service."""
import json
import os
import re
import socket
import sys
import time

class RedisError(RuntimeError):
    pass

class Redis:
    def __init__(self, port):
        self.socket = socket.create_connection(("127.0.0.1", port), timeout=3)
        self.file = self.socket.makefile("rb")

    def close(self):
        self.file.close()
        self.socket.close()

    def reply(self):
        line = self.file.readline(1024 * 1024)
        if not line.endswith(b"\r\n"):
            raise RedisError("Incomplete Redis response")
        kind, payload = line[:1], line[1:-2]
        if kind == b"+":
            return payload
        if kind == b"-":
            # Do not log commands or server payloads that could contain secrets.
            raise RedisError("Redis rejected the command")
        if kind == b":":
            return int(payload)
        if kind == b"$":
            length = int(payload)
            if length == -1:
                return None
            if not 0 <= length <= 4 * 1024 * 1024:
                raise RedisError("Invalid Redis bulk length")
            data = self.file.read(length + 2)
            if len(data) != length + 2 or not data.endswith(b"\r\n"):
                raise RedisError("Incomplete Redis bulk response")
            return data[:-2]
        if kind == b"*":
            count = int(payload)
            if count == -1:
                return None
            if not 0 <= count <= 10000:
                raise RedisError("Invalid Redis array length")
            return [self.reply() for _ in range(count)]
        raise RedisError("Unexpected Redis response type")

    def command(self, *args):
        encoded = [arg.encode("utf-8") for arg in args]
        request = b"*%d\r\n" % len(encoded)
        request += b"".join(b"$%d\r\n" % len(x) + x + b"\r\n" for x in encoded)
        self.socket.sendall(request)
        return self.reply()

def require(condition, message):
    if not condition:
        raise RedisError(message)

def connect(port, password, wait_seconds=120):
    deadline = time.monotonic() + wait_seconds
    while time.monotonic() < deadline:
        client = None
        try:
            client = Redis(port)
            require(client.command("AUTH", password) == b"OK", "Redis authentication failed")
            require(client.command("PING") == b"PONG", "Redis PING failed")
            return client
        except (OSError, RedisError, ValueError):
            if client is not None:
                client.close()
            time.sleep(2)
    raise RedisError("Redis did not accept authenticated connections within the readiness deadline")

def probe(client, resource_id, wait_seconds=30):
    prefix = "hm:redis:probe:" + resource_id + ":"
    key = prefix + "document"
    index = "hm-redis-probe-" + resource_id
    require(client.command("FT.CREATE", index, "ON", "JSON", "PREFIX", "1",
                           prefix, "SCHEMA", "$.status", "AS", "status", "TAG") == b"OK",
            "Redis JSON index creation failed")
    require(client.command("JSON.SET", key, "$", '{"status":"ready"}') == b"OK",
            "Redis JSON storage failed")
    document = client.command("JSON.GET", key, "$.status")
    require(isinstance(document, bytes) and json.loads(document) == ["ready"],
            "Redis JSON retrieval returned unexpected data")

    deadline = time.monotonic() + wait_seconds
    while time.monotonic() < deadline:
        matches = client.command("FT.SEARCH", index, "@status:{ready}", "NOCONTENT")
        if isinstance(matches, list) and matches == [1, key.encode()]:
            break
        time.sleep(1)
    else:
        raise RedisError("Redis indexed search did not return the probe document")

    # Delete precisely the probe index and document; no FLUSHDB/FLUSHALL.
    require(client.command("FT.DROPINDEX", index) == b"OK", "Probe index cleanup failed")
    require(client.command("DEL", key) == 1, "Probe document cleanup failed")
    require(client.command("EXISTS", key) == 0, "Probe document still exists")
    indexes = client.command("FT._LIST")
    require(isinstance(indexes, list) and index.encode() not in indexes,
            "Probe index still exists")

def main():
    if len(sys.argv) != 3 or not re.fullmatch(r"[a-f0-9]{32}", sys.argv[2]):
        sys.exit("Invalid Redis probe arguments.")
    port = int(sys.argv[1])
    password = os.environ.get("HM_REDIS_PASSWORD", "")
    if not 1 <= port <= 65535 or not re.fullmatch(r"[a-f0-9]{64}", password):
        sys.exit("Invalid Redis probe configuration.")
    client = None
    try:
        client = connect(port, password)
        probe(client, sys.argv[2])
    except (OSError, RedisError, ValueError) as error:
        # RedisError messages above are deliberately generic and omit command data.
        print("Redis capability probe failed: " + (str(error) if isinstance(error, RedisError) else type(error).__name__),
              file=sys.stderr)
        return 1
    finally:
        if client is not None:
            client.close()
    return 0

if __name__ == "__main__":
    sys.exit(main())
