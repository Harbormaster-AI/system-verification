#!/usr/bin/env bash
set -euo pipefail
: "${TRIVY_CACHE_DIR:?}" "${RUNNER_TEMP:?}"
cd -- "$RUNNER_TEMP"
# Trivy's native updater does not fetch an already-current local DB.
# In particular do NOT use skip-db-update flags to bypass freshness checks.
# Recover incomplete pairs before invoking the updater.
ensure_db() {
    local directory="$1" file="$2"
    shift 2
    if [[ ! -s "$directory/$file" || ! -s "$directory/metadata.json" ]]; then
        rm -f -- "$directory/metadata.json"
    fi
    for attempt in 1 2 3; do
        if trivy image --cache-dir "$TRIVY_CACHE_DIR" --timeout 10m "$@" &&
           [[ -s "$directory/$file" && -s "$directory/metadata.json" ]]; then
            echo "Trivy database ready: $file (local cache or refreshed)."
            return 0
        fi
        echo "::warning::Trivy database initialization failed (attempt $attempt of 3)."
        if (( attempt < 3 )); then sleep 15; fi
        if [[ ! -s "$directory/$file" || ! -s "$directory/metadata.json" ]]; then
            rm -f -- "$directory/metadata.json"
        fi
    done
    echo "::error::Unable to initialize $file."
    return 1
}

# Existing Harbormaster mirror order.
ensure_db "$TRIVY_CACHE_DIR/db" trivy.db --download-db-only --skip-db-update=false \
    --db-repository ghcr.io/aquasecurity/trivy-db:2 \
    --db-repository mirror.gcr.io/aquasec/trivy-db:2
if [[ "${HM_TRIVY_JAVA_DB:-false}" == true ]]; then
    ensure_db "$TRIVY_CACHE_DIR/java-db" trivy-java.db --download-java-db-only --skip-java-db-update=false \
        --java-db-repository ghcr.io/aquasecurity/trivy-java-db:1 \
        --java-db-repository mirror.gcr.io/aquasec/trivy-java-db:1
fi
