# Harbormaster shared Trivy verification preparation

## Installation

Merge these files into the system-verification repository:

- `.github/actions/security/trivy/action.yml`
- `.github/actions/security/trivy/prepare.sh`
- `.github/actions/security/trivy/verify-install.sh`
- `.github/actions/security/trivy/ensure-db.sh`
- `.github/workflows/spring-prebuild-verification.yml`

The workflow is based on the user's uploaded `spring-prebuild-verification(2).yml`. The main
`verify.yml` does not need to change: it already forwards the runner input and uses
the canonical Spring PRE_BUILD workflow. Do **not** replace it or any Redis/Confluent action.

The PRE_BUILD overlay fetches the new action from the trusted verification
workflow commit alongside `report.sh`. The application branch does not supply the
action implementation. Its existing scan and certification steps remain in the
workflow. The composite action itself is language-neutral.

## Usage in other reusable workflows

Add `.github/actions/security/trivy` to the trusted overlay's sparse-checkout paths,
then use:

```yaml
- name: Prepare Trivy
  id: trivy_setup
  uses: ./.hm-verification-overlay/.github/actions/security/trivy
```

The action defaults to the exact release **v0.77.0** (official release as of the
review date) rather than a floating latest. A caller can explicitly select an
approved exact version with `version: vX.Y.Z`; update the central default when
approving upgrades. The official setup-trivy action is pinned to the commit
advertised by its upstream README. GitHub cache actions use v4 for compatibility.
Upgrade and validate these pins under your normal supply-chain policy.

## Runner behavior

| Stage | Self-hosted Linux | GitHub-hosted Linux |
| --- | --- | --- |
| Binary | Reuse matching runner-local or PATH version; download on cold start, retain a versioned copy | Reuse matching PATH version or use official setup action's versioned binary cache |
| Vulnerability DB | Persistent, runner-specific cache beneath the service account's home | Restore compatible DB snapshot from GitHub Actions cache |
| DB initialization | Trivy checks freshness and downloads only when needed | Same, after cache restore |
| Cache save | Files remain on runner; no database cache upload | Save only DB directories, before scanning, on cache-key miss |
| Scan | Existing filesystem vulnerability scan | Existing filesystem vulnerability scan |

The first execution on each self-hosted runner/version may be cold because this
uses a new versioned cache. There is no sudo setup or manually scheduled DB
maintenance requirement. Optionally install the approved Trivy binary on the
runner's PATH in advance. A matching binary will be reused. The action creates
a retained copy for subsequent jobs even if the official installer used a
temporary path.

The self-hosted cache is scoped by runner name plus RUNNER_TEMP and version:
`$HOME/.cache/harbormaster/trivy/<runner-key>/<version>/cache`.
Separate runner installations on the same machine should keep unique names/temp
paths. The actions/cache key rotates in six-hour buckets, uses a version/OS/arch
prefix, and restores older compatible snapshots when no exact hit exists.
GitHub cache availability depends on workflow ref/branch scope, repository
cache policy, eviction and connectivity. There is no guaranteed warm cache.
The scan still allows native DB updates even on a cache hit. No skip-update
optimization or stale-cache exception was introduced.

The existing PRE_BUILD workflow only pre-initializes the vulnerability database.
Java index DB is still downloaded lazily by Trivy if needed. For a JAR-scanning
workflow, set `java-db: 'true'` to prewarm and also cache that database on hosted
runners. This avoids needlessly downloading a large Java database when scanning
only dependency descriptors.

## Verification behavior

Existing HIGH/CRITICAL severity, ignored unfixed vulnerabilities, existing
ignore-file selection, mirrors, timeout, exit-code 1, log capture and 30-point
DEPENDENCY_SECURITY success report are unchanged. Explicit memory scan cache
prevents persistent filesystem analysis results/lock contention. The cache
paths are outside the generated application tree. A failed setup reports a
zero-point SECURITY_SCAN failure and blocks PRE_BUILD. A failed scan now also
explicitly exits 1 even if the existing reporting helper returns.

Only use a persistent self-hosted runner/cache among jobs with the same trust
level. A process that can run arbitrary code under the runner account can
alter its local executable and DB cache, as well as other runner files. For
untrusted third-party intake, use isolated runners or a separately managed
trusted scanner/cache. Do not treat local/GitHub caches as a security boundary.
The database caches contain security tool data, not generated application source
or scan logs; the GitHub-hosted binary cache contains the scanner.

## Tests

From the extracted package root:

```sh
python -m unittest discover -s tests -v
```

Requires Python 3, Bash, GNU coreutils, and PyYAML. All 13 local tests passed
using a simulated Trivy CLI. They cover runner selection, local binary reuse,
version mismatch, per-runner cache isolation, cold/warm DB preparation, optional
Java DB, retry exhaustion, missing DB, remote-cache conditions and scan
pass/fail reporting. The real Trivy binary, network downloads, GitHub cache
service and GitHub Actions composite execution were not exercised locally.
Run once cold and once warm on both runner types before rollout. Compare timing
and report outcomes; confirm a vulnerability still blocks certification.

References:
- https://github.com/aquasecurity/setup-trivy
- https://github.com/aquasecurity/trivy/releases/
- https://trivy.dev/docs/latest/guide/configuration/db/
- https://github.com/actions/cache
