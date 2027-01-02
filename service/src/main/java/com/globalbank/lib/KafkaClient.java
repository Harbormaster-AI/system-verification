package com.globalbank.lib;

import com.globalbank.EventCatalog;
import org.apache.avro.generic.GenericRecord;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class KafkaClient {
  private final KafkaTemplate<String, GenericRecord> template;
  private final EventCatalog catalog;

  public KafkaClient(KafkaTemplate<String, GenericRecord> template, EventCatalog catalog) {
    this.template = template;
    this.catalog = catalog;
  }

  public void send(String key, GenericRecord event) {
    try {
      template.send(new ProducerRecord<>(catalog.outboundTopic(), key, event)).get();
    } catch (Exception error) {
      throw new IllegalStateException(
          "Unable to publish event to " + catalog.outboundTopic(), error);
    }
  }
}
