package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.UUID;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

@Node("StandingInstruction")
public class StandingInstruction {
  @Id
  @Property("graphId")
  @JsonIgnore
  private String graphId = UUID.randomUUID().toString();

  @org.springframework.data.neo4j.core.schema.Property("instructionId")
  private String instructionId;

  @org.springframework.data.neo4j.core.schema.CompositeProperty(converter = MoneyConverter.class)
  private Money amount;

  @org.springframework.data.neo4j.core.schema.Property("frequency")
  private String frequency;

  @org.springframework.data.neo4j.core.schema.Property("nextExecutionDate")
  private java.time.LocalDate nextExecutionDate;

  @org.springframework.data.neo4j.core.schema.Property("status")
  private String status;

  public StandingInstruction() {}

  public String getGraphId() {
    return graphId;
  }

  public void setGraphId(String value) {
    graphId = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return graphId == null ? Map.of() : Map.of("self", "/graph/StandingInstruction/" + graphId);
  }

  public String getInstructionId() {
    return instructionId;
  }

  public void setInstructionId(String value) {
    this.instructionId = value;
  }

  public Money getAmount() {
    return amount;
  }

  public void setAmount(Money value) {
    this.amount = value;
  }

  public String getFrequency() {
    return frequency;
  }

  public void setFrequency(String value) {
    this.frequency = value;
  }

  public java.time.LocalDate getNextExecutionDate() {
    return nextExecutionDate;
  }

  public void setNextExecutionDate(java.time.LocalDate value) {
    this.nextExecutionDate = value;
  }

  public String getStatus() {
    return status;
  }

  public void setStatus(String value) {
    this.status = value;
  }
}
