# Harbormaster — reusable Confluent verification infrastructure

Copy the included `.github/actions/infrastructure/confluent/` tree into the canonical
system-verification repository. It has no dependency on Spring Boot or Harbormaster
scoring. It is designed for Linux verification jobs with a local Docker daemon,
Bash, Python 3, curl and GNU timeout available.

## Responsibility boundary

| Shared infrastructure action | Dependent verification workflow |
| --- | --- |
| Select exact matching Confluent image tags | Decide whether Confluent is required |
| Create a unique Docker network and start a one-node KRaft broker and Schema Registry | Select and pass the version from verificationOptions |
| Set up internal and loopback host listeners | Start the generated application or run its tests |
| Wait for Kafka admin readiness, host TCP connectivity and Registry REST readiness | Configure Spring/Kafka properties and run application-level message and schema tests |
| Return connection values and image names | Post Harbormaster tier-specific evidence, results and scores |
| Remove owned containers, anonymous volumes and network | Stop the application first, call infrastructure cleanup in every applicable job |

This is local CI infrastructure, not a production or Confluent Cloud topology.
The first release uses two images: `confluentinc/cp-kafka` and
`confluentinc/cp-schema-registry`. Matching version tags are required, with no
`latest` or version ranges. The specific release must be confirmed against the
reference application's dependencies and tested in the real verification runner.

## Integration contract

Both BUILD and RUNTIME run the provision action independently, then use the
runner-host outputs. DELIVERY provisions independently and uses the Docker
outputs with the returned network. Do not pass endpoints between GitHub jobs;
jobs can execute on different runners. Use one Confluent stack per job.

The action returns:

- `bootstrapServers`: loopback Kafka endpoint with a job-specific port
- `schemaRegistryUrl`: loopback HTTP endpoint with an assigned port
- `dockerBootstrapServers`: Kafka endpoint inside the isolated network
- `dockerSchemaRegistryUrl`: Schema Registry endpoint inside that network
- `networkName`: the isolated Docker network
- `kafkaImage`, `schemaRegistryImage`: selected image references for evidence

The action registers `HM_CONFLUENT_RESOURCE_ID` internally for cleanup. Do not
replace it in a dependent workflow. No application-specific properties or scoring
are emitted by the shared action.

### 1. Input definitions in each reusable workflow

Add these to the existing `on.workflow_call.inputs` (preserve all existing
inputs and defaults):

```yaml
messagingType:
  description: Optional messaging infrastructure (confluent or none).
  type: string
  required: false
  default: ''
messagingVersion:
  description: Exact Confluent Platform x.y.z release, required when selected.
  type: string
  required: false
  default: ''
```

Also implement the independent `databaseType: none` path in the dependent
workflows. For example, Spring BUILD's existing MySQL service image condition
and MySQL configuration-step condition must both exclude `none`. Leave legacy
empty databaseType behavior unchanged.

### 2. Use trusted verification action source

The existing Spring BUILD checks out a generated branch, then overlays
`report.sh` from the verification commit. Extend the existing trusted overlay
checkout with the infrastructure directory:

```yaml
- name: Overlay verification actions
  uses: actions/checkout@v4
  with:
    repository: ${{ github.repository }}
    ref: ${{ github.sha }}
    path: .hm-verification-overlay
    sparse-checkout: |
      .github/actions/common
      .github/actions/infrastructure/confluent
    sparse-checkout-cone-mode: false
```

Keep the existing report.sh install step. Use the overlay action path below so
the provisioning code is not taken from the generated application branch.
This assumes the canonical workflow source is the same repository and ref as
the existing report.sh overlay. If a caller is moved to another repository,
adjust that trusted checkout accordingly.

### 3. BUILD and RUNTIME (host processes)

Place provisioning before the application needs Kafka or Schema Registry,
normally immediately before integration testing or application startup.

```yaml
- name: Provision Confluent
  if: inputs.messagingType == 'confluent'
  id: confluent
  uses: ./.hm-verification-overlay/.github/actions/infrastructure/confluent
  with:
    version: ${{ inputs.messagingVersion }}

- name: Configure Confluent for Spring Boot
  if: inputs.messagingType == 'confluent'
  shell: bash
  env:
    KAFKA_ENDPOINT: ${{ steps.confluent.outputs.bootstrapServers }}
    REGISTRY_ENDPOINT: ${{ steps.confluent.outputs.schemaRegistryUrl }}
    KAFKA_IMAGE: ${{ steps.confluent.outputs.kafkaImage }}
    REGISTRY_IMAGE: ${{ steps.confluent.outputs.schemaRegistryImage }}
  run: |
    printf 'SPRING_KAFKA_BOOTSTRAP_SERVERS=%s\n' "$KAFKA_ENDPOINT" >> "$GITHUB_ENV"
    printf 'SPRING_KAFKA_PROPERTIES_SCHEMA_REGISTRY_URL=%s\n' "$REGISTRY_ENDPOINT" >> "$GITHUB_ENV"
    source .github/actions/common/report.sh
    post_pass "BUILD" "CONFLUENT_PROVISIONING" 0 \
      "Confluent verification infrastructure is ready." \
      "Kafka admin and Schema Registry subjects API passed: $KAFKA_IMAGE; $REGISTRY_IMAGE."

- name: Record Confluent provisioning failure
  if: ${{ failure() && steps.confluent.outcome == 'failure' }}
  shell: bash
  run: |
    source .github/actions/common/report.sh
    post_fail "BUILD" "CONFLUENT_PROVISIONING" 0 \
      "Confluent provisioning failed." "See the provisioning action logs."
    post_terminate_build
```

For RUNTIME adapt the tier name, termination/reporting conventions and step
placement to the actual runtime workflow. The Spring property names above are
standard Spring Kafka mappings; verify that the reference application consumes
them (rather than custom or overriding producer/consumer settings).

### 4. DELIVERY (application container)

Run the same provision action in the delivery job before starting the application
container. Use container-network endpoints, not the loopback host endpoints.

The following is an illustrative replacement for the relevant Docker launch
arguments (retain existing image, naming, published ports, other dependencies,
health check and cleanup logic):

```yaml
- name: Start application container
  if: inputs.messagingType == 'confluent'
  shell: bash
  env:
    CONFLUENT_NETWORK: ${{ steps.confluent.outputs.networkName }}
    KAFKA_ENDPOINT: ${{ steps.confluent.outputs.dockerBootstrapServers }}
    REGISTRY_ENDPOINT: ${{ steps.confluent.outputs.dockerSchemaRegistryUrl }}
  run: |
    docker run -d \
      --network "$CONFLUENT_NETWORK" \
      -e "SPRING_KAFKA_BOOTSTRAP_SERVERS=$KAFKA_ENDPOINT" \
      -e "SPRING_KAFKA_PROPERTIES_SCHEMA_REGISTRY_URL=$REGISTRY_ENDPOINT" \
      "$APP_IMAGE"
```

Here `APP_IMAGE` stands for the image variable used by the delivery workflow.
If an existing database requires a separate Docker network, create the application
container first, connect it to the Confluent network as well as the existing
network, and only then start the application. Remove the application container
before cleaning up the Confluent network.

### 5. Cleanup in every dependent job

After application's own shutdown/cleanup, call the cleanup action, including
when earlier steps fail. No resource identifier is needed as an input.

```yaml
- name: Clean up Confluent
  if: ${{ always() && inputs.messagingType == 'confluent' && env.HM_CONFLUENT_RESOURCE_ID != '' }}
  id: confluent_cleanup
  uses: ./.hm-verification-overlay/.github/actions/infrastructure/confluent/cleanup

- name: Record Confluent cleanup failure
  if: ${{ always() && steps.confluent_cleanup.outcome == 'failure' }}
  shell: bash
  run: |
    source .github/actions/common/report.sh
    post_fail "BUILD" "CONFLUENT_CLEANUP" 0 \
      "Confluent cleanup failed." "See the cleanup action logs."
```

Change the report tier for RUNTIME and DELIVERY. Failed start attempts also
perform immediate best-effort rollback. On a forced runner shutdown neither
GitHub's cleanup step nor the process trap is guaranteed to run; use scoped
operational housekeeping on persistent runners. A port collision causes a
safe provisioning failure because the broker must advertise its host port.

## Certification boundary

Successful provisioning is a zero-point prerequisite, not evidence that a
generated application's Confluent integration works. Its integration tests
must demonstrate a real publish/consume round trip using Confluent's schema
serializer/deserializer, and confirm the matching schema exists in Schema
Registry. RUNTIME and DELIVERY must retain their application-level health/smoke
checks. Do not change existing tier scoring or PUBLISH behavior.

## Validation

Run the included mocked lifecycle tests with:

```bash
python3 tests/test_lifecycle.py
```

The tests exercise the actual scripts with stubbed Docker and network
commands. They do not replace real Docker-backed verification. The package has
not been run against a live broker or registry in this environment.

References:

- [Confluent Docker configuration](https://docs.confluent.io/platform/current/installation/docker/config-reference.html)
- [GitHub composite actions](https://docs.github.com/en/actions/tutorials/create-actions/create-a-composite-action)
