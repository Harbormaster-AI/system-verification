#!/usr/bin/env bash
set -euo pipefail
: "${GITHUB_ENV:?}" "${GITHUB_OUTPUT:?}" "${GITHUB_PATH:?}" "${RUNNER_TEMP:?}"
[[ "${HM_TRIVY_VERSION:-}" =~ ^v[0-9]+\.[0-9]+\.[0-9]+$ ]] || { echo "::error::Trivy requires an exact version (vX.Y.Z)."; exit 1; }
[[ "${HM_TRIVY_JAVA_DB:-}" == true || "${HM_TRIVY_JAVA_DB:-}" == false ]] || { echo "::error::java-db must be true or false."; exit 1; }
[[ "${HM_TRIVY_RUNNER_OS:-}" == Linux ]] || { echo "::error::This action requires a Linux runner."; exit 1; }
[[ "${HM_TRIVY_RUNNER_ARCH:-}" =~ ^(X64|ARM64|ARM|X86)$ ]] || { echo "::error::Unsupported runner architecture."; exit 1; }

# One persistent cache per runner installation and scanner version. This avoids
# concurrent updates to the same DB when multiple runner agents share a host.
case "${HM_TRIVY_RUNNER_ENV:-}" in
    self-hosted)
        : "${HOME:?}" "${RUNNER_NAME:?}"
        runner_key=$(printf '%s\n%s\n' "$RUNNER_NAME" "$RUNNER_TEMP" | sha256sum | cut -c1-24)
        root="$HOME/.cache/harbormaster/trivy/$runner_key/$HM_TRIVY_VERSION"
        ;;
    github-hosted)
        root="$RUNNER_TEMP/harbormaster-trivy/$HM_TRIVY_VERSION"
        ;;
    *) echo "::error::Unknown runner environment."; exit 1 ;;
esac
cache_dir="$root/cache"
tool_dir="$root/bin"
mkdir -p -- "$cache_dir" "$tool_dir"
cd -- "$RUNNER_TEMP"
# Never look for scanner config in the generated application's directory here.
export TRIVY_CACHE_DIR="$cache_dir"
version_matches() {
    local output
    output=$("$1" --version 2>/dev/null) || return 1
    grep -Fxq "Version: ${HM_TRIVY_VERSION#v}" <<< "$output"
}
installed=false
if [[ -x "$tool_dir/trivy" ]] && version_matches "$tool_dir/trivy"; then
    printf '%s\n' "$tool_dir" >> "$GITHUB_PATH"
    installed=true
    echo "Reusing runner-local Trivy $HM_TRIVY_VERSION."
elif candidate=$(type -P trivy) && version_matches "$candidate"; then
    installed=true
    echo "Reusing Trivy $HM_TRIVY_VERSION from PATH."
fi

# Rotate immutable GitHub cache keys every six hours; on a miss, restore
# the most recent compatible entry. Trivy decides whether it needs updating.
bucket=$(( $(date -u +%s) / 21600 ))
prefix="hm-trivy-db-v1-$HM_TRIVY_RUNNER_OS-$HM_TRIVY_RUNNER_ARCH-$HM_TRIVY_VERSION-java-$HM_TRIVY_JAVA_DB-"
{
    printf 'cache-dir=%s\n' "$cache_dir"
    printf 'tool-dir=%s\n' "$tool_dir"
    printf 'installed=%s\n' "$installed"
    printf 'cache-key=%s%s\n' "$prefix" "$bucket"
    printf 'cache-prefix=%s\n' "$prefix"
    printf 'cache-paths<<HM_TRIVY_CACHE_PATHS\n%s/db\n' "$cache_dir"
    if [[ "$HM_TRIVY_JAVA_DB" == true ]]; then printf '%s/java-db\n' "$cache_dir"; fi
    printf 'HM_TRIVY_CACHE_PATHS\n'
} >> "$GITHUB_OUTPUT"
{
    printf 'TRIVY_CACHE_DIR=%s\n' "$cache_dir"
    printf 'TRIVY_SKIP_DB_UPDATE=false\nTRIVY_SKIP_JAVA_DB_UPDATE=false\n'
} >> "$GITHUB_ENV"
