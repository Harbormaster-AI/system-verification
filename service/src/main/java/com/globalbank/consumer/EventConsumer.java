package com.globalbank.consumer;

import com.globalbank.service.EventService;
import org.apache.avro.generic.GenericRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
public class EventConsumer {
  private static final Logger LOG = LoggerFactory.getLogger(EventConsumer.class);
  private final EventService service;

  public EventConsumer(EventService service) {
    this.service = service;
  }

  @KafkaListener(
      topics = "#{@eventCatalog.inboundTopic}",
      groupId = "#{@eventCatalog.groupId}",
      containerFactory = "kafkaListenerContainerFactory",
      autoStartup = "${kafka.listener-auto-startup:true}")
  public void listen(
      @Header(KafkaHeaders.RECEIVED_KEY) String key, @Payload GenericRecord command) {
    try {
      service.process(key, command);
    } catch (Exception error) {
      LOG.error("Unable to process command", error);
    }
  }
}
