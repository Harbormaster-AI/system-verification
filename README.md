# Harbormaster Redis OM verification integration

This package extends the previously prepared Confluent-enabled shared workflows
to support Redis as a Spring Boot persistence technology, without requiring
Confluent or changing the default database behavior.

Redis OM Spring is a Java library, not a separate server. The official Redis 8
image includes JSON and Query Engine features previously shipped through Redis
Stack. The first blueprint should use Spring Boot 4.x, Java 21, Redis OM Spring
2.x and a tested, exact Redis 8.x.y release.

## Install

Copy/merge the following files into the system-verification repository:

- `.github/actions/infrastructure/redis/` (new, including cleanup sub-action)
- `.github/workflows/verify.yml`
- `.github/workflows/spring-build-verification.yml`
- `.github/workflows/spring-runtime-verification.yml`
- `.github/workflows/delivery-verification.yml`

The workflow versions are derived from the previously delivered Confluent-enabled
files, not a fresh checkout of the current live repository. Review/merge any
subsequent Copilot changes rather than overwriting them. Keep the existing
Confluent infrastructure directory, common reporting action and other workflows.
No PRE_BUILD or PUBLISH changes are needed for this integration. Workflow names
remain technology-neutral wherever they already were.

## Dispatch options

Merge these fields into the usual full verificationOptions payload:

```json
{
  "technology": "springboot",
  "languageVersion": "21",
  "databaseType": "redis",
  "databaseVersion": "8.0.0"
}
```

8.0.0 is an example release tag, not a recommendation to use an old patch in
production. Select a supported patch tested with the blueprint and pin it.
No new fields are necessary for Redis. Use the existing optional messagingType
and messagingVersion if Confluent is also needed. Redis + Confluent delivery
requires Docker Engine and CLI 25+ (API 1.44+). Redis is the primary persistence
choice in this revision. A cache alongside another primary datastore would be
a separate, independently configured capability.

## What we verify

- BUILD, RUNTIME and DELIVERY each start a fresh authenticated Redis container
  on a unique Docker bridge network, with an ephemeral runner-loopback port.
- Readiness requires PING, JSON document write/read, JSON index creation, actual
  indexed search and removal of the disposable probe document and index.
- BUILD runs the existing Maven/Gradle tests, then checks the real Redis
  instance for an application-created JSON index. The probe index never counts.
- RUNTIME starts the packaged application with runner Redis connection settings.
- DELIVERY starts the built application image with Redis's network DNS alias
  redis:6379 and the appropriate network attachment, plus Confluent if selected.
- Always-run cleanup removes only resources bearing the job's unique ownership
  label, including any anonymous volumes associated with the Redis container.
- Redis prerequisite checks are zero-point checks: failures block verification
  without changing the existing point allocation or publication policy.

## Application contract

The application must read standard external Spring Boot properties
(`spring.data.redis.host`, `port`, `username`, `password`). The workflow supplies
`SPRING_DATA_REDIS_HOST`, `SPRING_DATA_REDIS_PORT`,
`SPRING_DATA_REDIS_USERNAME` (default), `SPRING_DATA_REDIS_PASSWORD`.
Do not hardcode localhost or use an independent Testcontainers Redis instance
when running verification tests. Isolated local-development configurations are
fine if the verification profile uses the supplied service.

Use Redis OM Spring document/repository abstractions, indexed fields and
the appropriate annotation processing for repository/metamodel generation.
Provide tests that create, retrieve, update and delete a document, plus at least
one indexed query with assertions on results. Leave at least one application JSON
index after the tests; the test records themselves may be removed. An index is
evidence of actual index creation, not by itself proof of full CRUD/query behavior.
Keep the existing application health endpoint contract for RUNTIME/DELIVERY;
where possible make health dependent on Redis connectivity.

The service password is random per job, masked in GitHub Actions and passed to
the application via environment variables (not action outputs). Docker daemon
administrators can inspect container configuration; this is disposable CI
infrastructure, not a production Redis deployment.

## Local tests

```sh
python -m unittest discover -s tests -v
```

Python 3 and PyYAML are required for the test suite. The 20 test cases check
lifecycle, mock protocol, option validation, index evidence, runner variables and
Docker launch logic, including an older Docker API rejection and legacy paths.
All passed locally. Docker was not available in the authoring environment:
no real Redis image or GitHub Actions run was executed. Perform a live verification
with the exact selected image and reference application before certification.
Rerun legacy MySQL/MongoDB/Neo4j and Confluent-only profiles for regression
confidence. This package is not itself a certified blueprint.

## References

- https://redis.io/docs/latest/operate/oss_and_stack/stack-with-enterprise/modules-lifecycle/
- https://redis.github.io/redis-om-spring/redis-om-spring/current/setup.html
- https://github.com/redis/redis-om-spring
