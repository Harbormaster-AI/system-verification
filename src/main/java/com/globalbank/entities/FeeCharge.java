package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.UUID;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

@Node("FeeCharge")
public class FeeCharge {
  @Id
  @Property("graphId")
  @JsonIgnore
  private String graphId = UUID.randomUUID().toString();

  @org.springframework.data.neo4j.core.schema.Property("feeCode")
  private String feeCode;

  @org.springframework.data.neo4j.core.schema.Property("feeType")
  private String feeType;

  @org.springframework.data.neo4j.core.schema.CompositeProperty(converter = MoneyConverter.class)
  private Money amount;

  @org.springframework.data.neo4j.core.schema.Property("appliedOn")
  private java.time.LocalDate appliedOn;

  public FeeCharge() {}

  public String getGraphId() {
    return graphId;
  }

  public void setGraphId(String value) {
    graphId = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return graphId == null ? Map.of() : Map.of("self", "/graph/FeeCharge/" + graphId);
  }

  public String getFeeCode() {
    return feeCode;
  }

  public void setFeeCode(String value) {
    this.feeCode = value;
  }

  public String getFeeType() {
    return feeType;
  }

  public void setFeeType(String value) {
    this.feeType = value;
  }

  public Money getAmount() {
    return amount;
  }

  public void setAmount(Money value) {
    this.amount = value;
  }

  public java.time.LocalDate getAppliedOn() {
    return appliedOn;
  }

  public void setAppliedOn(java.time.LocalDate value) {
    this.appliedOn = value;
  }
}
