#!/usr/bin/env bash
set -euo pipefail

version="${HM_CONFLUENT_VERSION:-}"
if [[ ! "$version" =~ ^[0-9]+\.[0-9]+\.[0-9]+$ || ${#version} -gt 128 ]]; then
    echo "::error::Confluent version must be an exact x.y.z release."
    exit 1
fi
if [[ -n "${HM_CONFLUENT_RESOURCE_ID:-}" ]]; then
    echo "::error::This job already has registered Confluent infrastructure. Clean it up first."
    exit 1
fi
: "${GITHUB_ENV:?GitHub Actions environment file is required}"
: "${GITHUB_OUTPUT:?GitHub Actions output file is required}"

action_dir="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd)"
kafka_image="confluentinc/cp-kafka:$version"
registry_image="confluentinc/cp-schema-registry:$version"

# Pull both images before allocating a port or creating resources.
# No generated application artifacts or secrets are stored here.
timeout 300s docker pull "$kafka_image"
timeout 300s docker pull "$registry_image"

# Kafka StorageTool accepts a URL-safe, unpadded base64 UUID as a cluster ID.
read -r resource_id cluster_id < <(python3 - <<'PY'
import base64
import uuid
print(uuid.uuid4().hex, base64.urlsafe_b64encode(uuid.uuid4().bytes).decode().rstrip("="))
PY
)
if [[ ! "$resource_id" =~ ^[a-f0-9]{32}$ || ! "$cluster_id" =~ ^[A-Za-z0-9_-]{22}$ ]]; then
    echo "::error::Unable to create Confluent verification identifiers."
    exit 1
fi
export HM_CONFLUENT_RESOURCE_ID="$resource_id"
label="io.harbormaster.verification.confluent=$resource_id"
network="hm-confluent-$resource_id"
kafka="hm-kafka-$resource_id"
registry="hm-schema-registry-$resource_id"

# Register ownership before making changes. This survives a failed start step
# and gives the dependent workflow's always() cleanup a second chance.
printf 'HM_CONFLUENT_RESOURCE_ID=%s\n' "$resource_id" >> "$GITHUB_ENV"

rollback() {
    local rc=$?
    trap - EXIT INT TERM
    if (( rc != 0 )); then
        echo "::error::Confluent provisioning failed (exit $rc)."
        # Logs only from containers carrying this exact ownership label.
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

# Kafka must advertise its published host port before starting. Ask the host
# for an available ephemeral port and bind it immediately. If a concurrent
# process claims it first, Docker rejects the bind and the action rolls back.
kafka_port=$(python3 - <<'PY'
import socket
with socket.socket(socket.AF_INET, socket.SOCK_STREAM) as sock:
    sock.bind(("127.0.0.1", 0))
    print(sock.getsockname()[1])
PY
)
[[ "$kafka_port" =~ ^[0-9]+$ ]]

docker run -d \
    --name "$kafka" --hostname kafka --network "$network" --network-alias kafka \
    --label "$label" \
    --publish "127.0.0.1:$kafka_port:9092" \
    --env "CLUSTER_ID=$cluster_id" \
    --env KAFKA_NODE_ID=1 \
    --env KAFKA_PROCESS_ROLES=broker,controller \
    --env KAFKA_CONTROLLER_QUORUM_VOTERS=1@kafka:29093 \
    --env KAFKA_CONTROLLER_LISTENER_NAMES=CONTROLLER \
    --env KAFKA_INTER_BROKER_LISTENER_NAME=INTERNAL \
    --env KAFKA_LISTENER_SECURITY_PROTOCOL_MAP=INTERNAL:PLAINTEXT,EXTERNAL:PLAINTEXT,CONTROLLER:PLAINTEXT \
    --env KAFKA_LISTENERS=INTERNAL://0.0.0.0:29092,EXTERNAL://0.0.0.0:9092,CONTROLLER://0.0.0.0:29093 \
    --env "KAFKA_ADVERTISED_LISTENERS=INTERNAL://kafka:29092,EXTERNAL://127.0.0.1:$kafka_port" \
    --env KAFKA_OFFSETS_TOPIC_REPLICATION_FACTOR=1 \
    --env KAFKA_TRANSACTION_STATE_LOG_REPLICATION_FACTOR=1 \
    --env KAFKA_TRANSACTION_STATE_LOG_MIN_ISR=1 \
    --env KAFKA_GROUP_INITIAL_REBALANCE_DELAY_MS=0 \
    "$kafka_image" >/dev/null

# Verify that Docker published the precise endpoint Kafka advertises.
kafka_binding=$(docker port "$kafka" 9092/tcp)
if [[ "$kafka_binding" != "127.0.0.1:$kafka_port" ]]; then
    echo "::error::Kafka has an unexpected host port binding."
    exit 1
fi

# Bounded, protocol-level internal Kafka check. Also verify that the external
# listener is reachable from the runner. The generated tests must exercise
# the full host-side Kafka protocol and Confluent serializers.
kafka_ready=false
deadline=$((SECONDS + 150))
while (( SECONDS < deadline )); do
    if timeout --kill-after=2s 15s docker exec "$kafka" \
        kafka-topics --bootstrap-server kafka:29092 --list >/dev/null 2>&1 &&
        python3 - "$kafka_port" <<'PY'
import socket
import sys
with socket.create_connection(("127.0.0.1", int(sys.argv[1])), timeout=2):
    pass
PY
    then
        kafka_ready=true
        break
    fi
    sleep 3
done
if [[ "$kafka_ready" != true ]]; then
    echo "::error::Confluent Kafka did not pass readiness checks."
    exit 1
fi

# Schema Registry needs the internal Kafka listener. Docker can assign its
# host port dynamically because the registry does not advertise this port
# back to Kafka clients.
docker run -d \
    --name "$registry" --hostname schema-registry \
    --network "$network" --network-alias schema-registry --label "$label" \
    --publish 127.0.0.1::8081 \
    --env SCHEMA_REGISTRY_HOST_NAME=schema-registry \
    --env SCHEMA_REGISTRY_LISTENERS=http://0.0.0.0:8081 \
    --env SCHEMA_REGISTRY_KAFKASTORE_BOOTSTRAP_SERVERS=PLAINTEXT://kafka:29092 \
    --env SCHEMA_REGISTRY_KAFKASTORE_TOPIC_REPLICATION_FACTOR=1 \
    "$registry_image" >/dev/null

registry_binding=$(docker port "$registry" 8081/tcp)
if [[ ! "$registry_binding" =~ ^127\.0\.0\.1:[0-9]+$ ]]; then
    echo "::error::Schema Registry has an unexpected host port binding."
    exit 1
fi
registry_url="http://$registry_binding"

registry_ready=false
deadline=$((SECONDS + 150))
while (( SECONDS < deadline )); do
    if curl --noproxy '*' --fail --silent --max-time 5 "$registry_url/subjects" |
        python3 -c 'import json, sys; sys.exit(0 if isinstance(json.load(sys.stdin), list) else 1)' 2>/dev/null
    then
        registry_ready=true
        break
    fi
    sleep 3
done
if [[ "$registry_ready" != true ]]; then
    echo "::error::Confluent Schema Registry did not return a valid subject list."
    exit 1
fi

# Publish only usable connection details, and only after both readiness checks.
{
    printf 'bootstrapServers=%s\n' "$kafka_binding"
    printf 'schemaRegistryUrl=%s\n' "$registry_url"
    printf 'dockerBootstrapServers=kafka:29092\n'
    printf 'dockerSchemaRegistryUrl=http://schema-registry:8081\n'
    printf 'networkName=%s\n' "$network"
    printf 'kafkaImage=%s\n' "$kafka_image"
    printf 'schemaRegistryImage=%s\n' "$registry_image"
} >> "$GITHUB_OUTPUT"

echo "Confluent Kafka admin request, runner listener and Schema Registry subjects API passed."
echo "Kafka image: $kafka_image"
echo "Schema Registry image: $registry_image"
trap - EXIT INT TERM
