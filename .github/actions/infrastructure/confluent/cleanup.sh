#!/usr/bin/env bash
set -euo pipefail

resource_id="${HM_CONFLUENT_RESOURCE_ID:-}"
if [[ -z "$resource_id" ]]; then
    echo "No Confluent resources were registered for cleanup."
    exit 0
fi
if [[ ! "$resource_id" =~ ^[a-f0-9]{32}$ ]]; then
    echo "::error::Invalid Confluent resource identifier; refusing Docker cleanup."
    exit 1
fi

label="io.harbormaster.verification.confluent=$resource_id"
status=0
# Select by the unique ownership label, never by an unscoped name or global prune.
if containers=$(docker ps -aq --filter "label=$label"); then
    while IFS= read -r id; do
        [[ -n "$id" ]] || continue
        docker rm -f -v "$id" >/dev/null || status=1
    done <<< "$containers"
else
    status=1
fi

if networks=$(docker network ls -q --filter "label=$label"); then
    while IFS= read -r id; do
        [[ -n "$id" ]] || continue
        docker network rm "$id" >/dev/null || status=1
    done <<< "$networks"
else
    status=1
fi

if (( status != 0 )); then
    echo "::error::Confluent cleanup failed. Check for attached application containers or a Docker daemon error."
    exit 1
fi

# Subsequent cleanup calls are safe even after partial provisioning or rollback.
if [[ -n "${GITHUB_ENV:-}" ]]; then
    printf 'HM_CONFLUENT_RESOURCE_ID=\n' >> "$GITHUB_ENV"
fi
echo "Confluent verification containers, anonymous volumes and network removed."
