package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.UUID;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

@Node("ScreeningResult")
public class ScreeningResult {
  @Id
  @Property("graphId")
  @JsonIgnore
  private String graphId = UUID.randomUUID().toString();

  @org.springframework.data.neo4j.core.schema.Property("screeningDate")
  private java.time.LocalDate screeningDate;

  @org.springframework.data.neo4j.core.schema.Property("outcome")
  private String outcome;

  @org.springframework.data.neo4j.core.schema.Property("provider")
  private String provider;

  public ScreeningResult() {}

  public String getGraphId() {
    return graphId;
  }

  public void setGraphId(String value) {
    graphId = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return graphId == null ? Map.of() : Map.of("self", "/graph/ScreeningResult/" + graphId);
  }

  public java.time.LocalDate getScreeningDate() {
    return screeningDate;
  }

  public void setScreeningDate(java.time.LocalDate value) {
    this.screeningDate = value;
  }

  public String getOutcome() {
    return outcome;
  }

  public void setOutcome(String value) {
    this.outcome = value;
  }

  public String getProvider() {
    return provider;
  }

  public void setProvider(String value) {
    this.provider = value;
  }
}
