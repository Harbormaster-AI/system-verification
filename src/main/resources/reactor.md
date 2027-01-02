# Generated Kafka Avro reactor

The `avro-schema` module owns model-generated command and event schemas and their Java classes. The `service` module owns the Spring MVC and Kafka application and depends on `avro-schema`.

Run `mvn clean verify` from the repository root to build both modules. Run `mvn -f avro-schema/pom.xml schema-registry:register` only when a configured Schema Registry is available. The explicit `service` verifier builds independently and writes its JAR under `service/target`.
