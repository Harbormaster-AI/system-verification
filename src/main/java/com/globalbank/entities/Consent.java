package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.UUID;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

@Node("Consent")
public class Consent {
  @Id
  @Property("graphId")
  @JsonIgnore
  private String graphId = UUID.randomUUID().toString();

  @org.springframework.data.neo4j.core.schema.Property("consentType")
  private String consentType;

  @org.springframework.data.neo4j.core.schema.Property("grantedOn")
  private java.time.LocalDate grantedOn;

  @org.springframework.data.neo4j.core.schema.Property("expiresOn")
  private java.time.LocalDate expiresOn;

  @org.springframework.data.neo4j.core.schema.Property("status")
  private String status;

  public Consent() {}

  public String getGraphId() {
    return graphId;
  }

  public void setGraphId(String value) {
    graphId = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return graphId == null ? Map.of() : Map.of("self", "/graph/Consent/" + graphId);
  }

  public String getConsentType() {
    return consentType;
  }

  public void setConsentType(String value) {
    this.consentType = value;
  }

  public java.time.LocalDate getGrantedOn() {
    return grantedOn;
  }

  public void setGrantedOn(java.time.LocalDate value) {
    this.grantedOn = value;
  }

  public java.time.LocalDate getExpiresOn() {
    return expiresOn;
  }

  public void setExpiresOn(java.time.LocalDate value) {
    this.expiresOn = value;
  }

  public String getStatus() {
    return status;
  }

  public void setStatus(String value) {
    this.status = value;
  }
}
