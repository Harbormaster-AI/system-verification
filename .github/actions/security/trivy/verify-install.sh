#!/usr/bin/env bash
set -euo pipefail
: "${RUNNER_TEMP:?}" "${GITHUB_PATH:?}" "${HM_TRIVY_TOOL_DIR:?}" "${HM_TRIVY_VERSION:?}"
cd -- "$RUNNER_TEMP"
binary=$(type -P trivy) || { echo "::error::Trivy was not installed."; exit 1; }
output=$("$binary" --version)
if ! grep -Fxq "Version: ${HM_TRIVY_VERSION#v}" <<< "$output"; then
    echo "::error::Trivy version did not match $HM_TRIVY_VERSION."
    exit 1
fi

# Keep one install per persistent runner. No sudo, and no remote cache for
# the self-hosted binary. A matching administrator-installed binary is reused.
if [[ "$HM_TRIVY_RUNNER_ENV" == self-hosted && ! "$binary" -ef "$HM_TRIVY_TOOL_DIR/trivy" ]]; then
    # PATH may contain an administrator-managed install or the setup action's
    # temporary install. Copy atomically to our runner-local versioned folder.
    tmp=$(mktemp "$HM_TRIVY_TOOL_DIR/.trivy.XXXXXXXX")
    trap 'rm -f -- "$tmp"' EXIT
    install -m 0755 -- "$binary" "$tmp"
    mv -f -- "$tmp" "$HM_TRIVY_TOOL_DIR/trivy"
    printf '%s\n' "$HM_TRIVY_TOOL_DIR" >> "$GITHUB_PATH"
fi
echo "Trivy $HM_TRIVY_VERSION is ready."
