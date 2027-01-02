#!/usr/bin/env bash
set -euo pipefail

version="${HM_REDIS_VERSION:-}"
if [[ ! "$version" =~ ^8\.[0-9]{1,3}\.[0-9]{1,3}$ ]]; then
    echo "::error::Select an exact Redis 8.x.y release, not a floating tag or image reference."
    exit 1
fi
if [[ -n "${HM_REDIS_RESOURCE_ID:-}" ]]; then
    echo "::error::This job already has registered Redis infrastructure."
    exit 1
fi
: "${GITHUB_ENV:?GitHub Actions environment file is required}"
: "${GITHUB_OUTPUT:?GitHub Actions output file is required}"

action_dir="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd)"
image="redis:$version"
timeout 300s docker pull "$image"

# Preserve the image's default Redis startup command, including module loading
# configuration/options. Replacing the command with bare redis-server can
# disable JSON and Search in some Redis 8 image versions.
image_cmd=$(docker image inspect --format '{{json .Config.Cmd}}' "$image")
if ! cmd_lines=$(python3 - "$image_cmd" <<'PY'
import json, sys
cmd = json.loads(sys.argv[1])
if (not isinstance(cmd, list) or not cmd or
    not all(isinstance(x, str) and not any(ord(c) < 32 or ord(c) == 127 for c in x) for x in cmd) or
    cmd[0].rsplit('/', 1)[-1] != 'redis-server'):
    sys.exit("Unexpected Redis image startup command.")
# JSON encoding preserves empty and whitespace-containing arguments.
for arg in cmd:
    print(json.dumps(arg))
PY
); then
    echo "::error::Unable to preserve the selected Redis image startup command."
    exit 1
fi
# Decode each argument using a NUL separator; no eval or shell splitting.
mapfile -d '' -t redis_cmd < <(python3 - "$cmd_lines" <<'PY'
import json, sys
for line in sys.argv[1].splitlines():
    sys.stdout.buffer.write(json.loads(line).encode() + b"\0")
PY
)
if (( ${#redis_cmd[@]} == 0 )); then
    echo "::error::Redis image startup command is empty."
    exit 1
fi

read -r resource_id password < <(python3 - <<'PY'
import secrets, uuid
print(uuid.uuid4().hex, secrets.token_hex(32))
PY
)
if [[ ! "$resource_id" =~ ^[a-f0-9]{32}$ || ! "$password" =~ ^[a-f0-9]{64}$ ]]; then
    echo "::error::Unable to generate isolated Redis verification credentials."
    exit 1
fi
printf '::add-mask::%s\n' "$password"
export HM_REDIS_RESOURCE_ID="$resource_id"
export HM_REDIS_PASSWORD="$password"
label="io.harbormaster.verification.redis=$resource_id"
network="hm-redis-$resource_id"
name="hm-redis-$resource_id"

# Persist ownership before creating resources. Keep the masked password in
# the current job environment only, not outputs, reports or artifacts.
printf 'HM_REDIS_RESOURCE_ID=%s\nHM_REDIS_PASSWORD=%s\n' "$resource_id" "$password" >> "$GITHUB_ENV"

rollback() {
    local rc=$?
    trap - EXIT INT TERM
    if (( rc != 0 )); then
        echo "::error::Redis provisioning failed (exit $rc)."
        local ids id
        if ids=$(docker ps -aq --filter "label=$label"); then
            while IFS= read -r id; do
                [[ -n "$id" ]] || continue
                timeout 15s docker logs --tail 60 "$id" 2>&1 || true
            done <<< "$ids"
        fi
        if ! bash "$action_dir/cleanup.sh"; then
            echo "::warning::Immediate rollback failed; the workflow must retry cleanup."
        fi
    fi
    exit "$rc"
}
trap rollback EXIT
trap 'exit 130' INT
trap 'exit 143' TERM

docker network create --driver bridge --label "$label" "$network" >/dev/null

# Redis is disposable verification infrastructure. No persistent named volumes
# or external ports. Docker chooses the free host port atomically.
container_id=$(docker run -d \
    --name "$name" --hostname redis --network "$network" --network-alias redis \
    --label "$label" --publish 127.0.0.1::6379 \
    "$image" "${redis_cmd[@]}" \
    --bind 0.0.0.0 --protected-mode yes --requirepass "$password" \
    --save "" --appendonly no)
if [[ ! "$container_id" =~ ^[a-f0-9]{64}$ ]]; then
    echo "::error::Docker did not return a valid Redis container ID."
    exit 1
fi
binding=$(docker port "$container_id" 6379/tcp)
if [[ ! "$binding" =~ ^127\.0\.0\.1:[0-9]+$ ]]; then
    echo "::error::Redis did not receive the expected loopback-only port binding."
    exit 1
fi
port="${binding##*:}"

# Exercise the actual runner-facing Redis protocol. This verifies more than
# PING and explicitly fails if Search or JSON is unavailable.
python3 "$action_dir/probe.py" "$port" "$resource_id"

{
    printf 'host=127.0.0.1\n'
    printf 'port=%s\n' "$port"
    printf 'dockerHost=redis\n'
    printf 'dockerPort=6379\n'
    printf 'networkName=%s\n' "$network"
    printf 'containerId=%s\n' "$container_id"
    printf 'redisImage=%s\n' "$image"
} >> "$GITHUB_OUTPUT"

echo "Redis authentication, JSON storage and indexed search passed; probe data removed."
echo "Redis image: $image"
trap - EXIT INT TERM
