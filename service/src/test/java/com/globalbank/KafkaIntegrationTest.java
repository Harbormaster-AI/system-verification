package com.globalbank;

import static org.assertj.core.api.Assertions.assertThat;
import com.github.tomakehurst.wiremock.WireMockServer;
import static com.github.tomakehurst.wiremock.client.WireMock.*;
import io.confluent.kafka.schemaregistry.client.rest.entities.SchemaString;
import io.confluent.kafka.serializers.KafkaAvroDeserializer;
import io.confluent.kafka.serializers.KafkaAvroDeserializerConfig;
import java.time.Duration;
import java.util.*;
import org.apache.avro.Schema;
import org.apache.avro.generic.GenericData;
import org.apache.avro.generic.GenericRecord;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.config.KafkaListenerEndpointRegistry;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.test.EmbeddedKafkaBroker;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.kafka.test.utils.ContainerTestUtils;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

@SpringBootTest(properties = {"kafka.inbound-topic=integration-command","kafka.outbound-topic=integration-event","kafka.listener-auto-startup=true"})
@ActiveProfiles("test")
@EmbeddedKafka(topics = {"integration-command","integration-event"}, partitions = 1)
class KafkaIntegrationTest {
  private static final WireMockServer registry = new WireMockServer(0);
  static { registry.start(); }
  @DynamicPropertySource static void properties(DynamicPropertyRegistry properties) {
    properties.add("kafka.schema-registry-url", registry::baseUrl);
    properties.add("kafka.schema.registry.url", registry::baseUrl);
  }
  @AfterAll static void stopRegistry() { registry.stop(); }
  @Autowired EmbeddedKafkaBroker broker;
  @Autowired EventCatalog catalog;
  @Autowired KafkaTemplate<String,GenericRecord> template;
  @Autowired KafkaListenerEndpointRegistry listeners;

  @Test void commandProducesAvroEvent() throws Exception {
    registry.resetAll();
    stub("integration-command", 1, catalog.commandSchema().toString());
    stub("integration-event", 2, catalog.eventSchema().toString());
    ContainerTestUtils.waitForAssignment(listeners.getListenerContainer("events"), 1);
    GenericRecord command = new GenericData.Record(catalog.commandSchema());
    for (Schema.Field field : catalog.commandSchema().getFields()) command.put(field.name(), sample(field.schema()));
    String key = UUID.randomUUID().toString();
    Map<String,Object> config = new HashMap<>();
    config.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, broker.getBrokersAsString());
    config.put(ConsumerConfig.GROUP_ID_CONFIG, "integration-" + UUID.randomUUID());
    config.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");
    config.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
    config.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, KafkaAvroDeserializer.class);
    config.put(KafkaAvroDeserializerConfig.SCHEMA_REGISTRY_URL_CONFIG, registry.baseUrl());
    config.put(KafkaAvroDeserializerConfig.SPECIFIC_AVRO_READER_CONFIG, true);
    config.put(KafkaAvroDeserializerConfig.VALUE_SUBJECT_NAME_STRATEGY, io.confluent.kafka.serializers.subject.TopicNameStrategy.class);
    try (var consumer = new KafkaConsumer<String,GenericRecord>(config)) {
      consumer.subscribe(List.of("integration-event"));
      template.send("integration-command", key, command).get();
      long deadline = System.currentTimeMillis() + 15000;
      while (System.currentTimeMillis() < deadline) {
        for (var record : consumer.poll(Duration.ofSeconds(1))) {
          if (key.equals(record.key())) {
            assertThat(record.value().getSchema().getFullName()).isEqualTo(catalog.eventSchema().getFullName());
            assertThat(record.value().getSchema().getFields().stream().map(Schema.Field::name).toList())
                .containsExactlyElementsOf(catalog.eventSchema().getFields().stream().map(Schema.Field::name).toList());
            for (Schema.Field field : catalog.eventSchema().getFields()) assertThat(record.value().get(field.name())).isNotNull();
            registry.verify(postRequestedFor(urlPathEqualTo("/subjects/integration-command-value")));
            registry.verify(postRequestedFor(urlPathEqualTo("/subjects/integration-event-value")));
            registry.verify(0, postRequestedFor(urlPathMatching("/subjects/.*/versions")));
            return;
          }
        }
      }
      throw new AssertionError("No Avro event received");
    }
  }

  private void stub(String topic, int id, String schema) throws java.io.IOException {
    String subject = topic + "-value";
    String body = new SchemaString(schema).toJson();
    registry.stubFor(post(urlPathEqualTo("/subjects/" + subject)).willReturn(okJson("{\"id\":" + id + "}")));
    registry.stubFor(get(urlPathEqualTo("/subjects/" + subject + "/versions/latest")).willReturn(okJson("{\"id\":" + id + "," + body.substring(1))));
    registry.stubFor(get(urlPathEqualTo("/schemas/ids/" + id)).willReturn(okJson(body)));
  }

  private Object sample(Schema schema) {
    if (schema.getType() == Schema.Type.UNION) return sample(schema.getTypes().stream().filter(s -> s.getType() != Schema.Type.NULL).findFirst().orElseThrow());
    if (schema.getType() == Schema.Type.RECORD) {
      GenericRecord record = new GenericData.Record(schema);
      for (Schema.Field field : schema.getFields()) record.put(field.name(), sample(field.schema()));
      return record;
    }
    return switch (schema.getType()) { case STRING -> "sample"; case INT -> 1; case LONG -> 1L; case DOUBLE -> 1.0; case BOOLEAN -> true; default -> null; };
  }
}
