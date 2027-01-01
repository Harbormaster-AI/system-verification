package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.UUID;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

@Node("KycProfile")
public class KycProfile {
  @Id
  @Property("graphId")
  @JsonIgnore
  private String graphId = UUID.randomUUID().toString();

  @org.springframework.data.neo4j.core.schema.Property("profileId")
  private String profileId;

  @org.springframework.data.neo4j.core.schema.Property("status")
  private String status;

  @org.springframework.data.neo4j.core.schema.Property("lastReviewedOn")
  private java.time.LocalDate lastReviewedOn;

  public KycProfile() {}

  public String getGraphId() {
    return graphId;
  }

  public void setGraphId(String value) {
    graphId = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return graphId == null ? Map.of() : Map.of("self", "/graph/KycProfile/" + graphId);
  }

  public String getProfileId() {
    return profileId;
  }

  public void setProfileId(String value) {
    this.profileId = value;
  }

  public String getStatus() {
    return status;
  }

  public void setStatus(String value) {
    this.status = value;
  }

  public java.time.LocalDate getLastReviewedOn() {
    return lastReviewedOn;
  }

  public void setLastReviewedOn(java.time.LocalDate value) {
    this.lastReviewedOn = value;
  }
}
