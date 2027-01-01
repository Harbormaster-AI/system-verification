package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.UUID;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

@Node("Dispute")
public class Dispute {
  @Id
  @Property("graphId")
  @JsonIgnore
  private String graphId = UUID.randomUUID().toString();

  @org.springframework.data.neo4j.core.schema.Property("disputeReference")
  private String disputeReference;

  @org.springframework.data.neo4j.core.schema.Property("raisedOn")
  private java.time.LocalDate raisedOn;

  @org.springframework.data.neo4j.core.schema.Property("reason")
  private String reason;

  @org.springframework.data.neo4j.core.schema.Property("status")
  private String status;

  public Dispute() {}

  public String getGraphId() {
    return graphId;
  }

  public void setGraphId(String value) {
    graphId = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return graphId == null ? Map.of() : Map.of("self", "/graph/Dispute/" + graphId);
  }

  public String getDisputeReference() {
    return disputeReference;
  }

  public void setDisputeReference(String value) {
    this.disputeReference = value;
  }

  public java.time.LocalDate getRaisedOn() {
    return raisedOn;
  }

  public void setRaisedOn(java.time.LocalDate value) {
    this.raisedOn = value;
  }

  public String getReason() {
    return reason;
  }

  public void setReason(String value) {
    this.reason = value;
  }

  public String getStatus() {
    return status;
  }

  public void setStatus(String value) {
    this.status = value;
  }
}
