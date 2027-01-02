package com.globalbank;

import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

@Component
@ConfigurationProperties("kafka")
@Validated
public class KafkaOptions {
  @NotBlank private String bootstrapServers = "localhost:9092";
  @NotBlank private String schemaRegistryUrl = "http://localhost:8081";
  private String eventEntity = "";
  private String inboundTopic = "";
  private String outboundTopic = "";
  private String groupId = "harbormaster-events";
  private boolean listenerAutoStartup = true;

  public String getBootstrapServers() {
    return bootstrapServers;
  }

  public void setBootstrapServers(String value) {
    bootstrapServers = value;
  }

  public String getSchemaRegistryUrl() {
    return schemaRegistryUrl;
  }

  public void setSchemaRegistryUrl(String value) {
    schemaRegistryUrl = value;
  }

  public String getEventEntity() {
    return eventEntity;
  }

  public void setEventEntity(String value) {
    eventEntity = value;
  }

  public String getInboundTopic() {
    return inboundTopic;
  }

  public void setInboundTopic(String value) {
    inboundTopic = value;
  }

  public String getOutboundTopic() {
    return outboundTopic;
  }

  public void setOutboundTopic(String value) {
    outboundTopic = value;
  }

  public String getGroupId() {
    return groupId;
  }

  public void setGroupId(String value) {
    groupId = value;
  }

  public boolean isListenerAutoStartup() {
    return listenerAutoStartup;
  }

  public void setListenerAutoStartup(boolean value) {
    listenerAutoStartup = value;
  }
}
