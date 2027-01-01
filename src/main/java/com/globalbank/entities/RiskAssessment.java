package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.UUID;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

@Node("RiskAssessment")
public class RiskAssessment {
  @Id
  @Property("graphId")
  @JsonIgnore
  private String graphId = UUID.randomUUID().toString();

  @org.springframework.data.neo4j.core.schema.Property("score")
  private Integer score;

  @org.springframework.data.neo4j.core.schema.Property("rating")
  private String rating;

  @org.springframework.data.neo4j.core.schema.Property("assessedOn")
  private java.time.LocalDate assessedOn;

  public RiskAssessment() {}

  public String getGraphId() {
    return graphId;
  }

  public void setGraphId(String value) {
    graphId = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return graphId == null ? Map.of() : Map.of("self", "/graph/RiskAssessment/" + graphId);
  }

  public Integer getScore() {
    return score;
  }

  public void setScore(Integer value) {
    this.score = value;
  }

  public String getRating() {
    return rating;
  }

  public void setRating(String value) {
    this.rating = value;
  }

  public java.time.LocalDate getAssessedOn() {
    return assessedOn;
  }

  public void setAssessedOn(java.time.LocalDate value) {
    this.assessedOn = value;
  }
}
