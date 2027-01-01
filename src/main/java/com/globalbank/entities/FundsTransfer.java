package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.UUID;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

@Node("FundsTransfer")
public class FundsTransfer {
  @Id
  @Property("graphId")
  @JsonIgnore
  private String graphId = UUID.randomUUID().toString();

  @org.springframework.data.neo4j.core.schema.Property("transferReference")
  private String transferReference;

  @org.springframework.data.neo4j.core.schema.CompositeProperty(converter = MoneyConverter.class)
  private Money amount;

  @org.springframework.data.neo4j.core.schema.Property("requestedDate")
  private java.time.LocalDate requestedDate;

  @org.springframework.data.neo4j.core.schema.Property("executionDate")
  private java.time.LocalDate executionDate;

  @org.springframework.data.neo4j.core.schema.Property("method")
  private String method;

  @org.springframework.data.neo4j.core.schema.Property("status")
  private String status;

  @org.springframework.data.neo4j.core.schema.Property("purpose")
  private String purpose;

  @org.springframework.data.neo4j.core.schema.CompositeProperty(converter = MoneyConverter.class)
  private Money feeAmount;

  public FundsTransfer() {}

  public String getGraphId() {
    return graphId;
  }

  public void setGraphId(String value) {
    graphId = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return graphId == null ? Map.of() : Map.of("self", "/graph/FundsTransfer/" + graphId);
  }

  public String getTransferReference() {
    return transferReference;
  }

  public void setTransferReference(String value) {
    this.transferReference = value;
  }

  public Money getAmount() {
    return amount;
  }

  public void setAmount(Money value) {
    this.amount = value;
  }

  public java.time.LocalDate getRequestedDate() {
    return requestedDate;
  }

  public void setRequestedDate(java.time.LocalDate value) {
    this.requestedDate = value;
  }

  public java.time.LocalDate getExecutionDate() {
    return executionDate;
  }

  public void setExecutionDate(java.time.LocalDate value) {
    this.executionDate = value;
  }

  public String getMethod() {
    return method;
  }

  public void setMethod(String value) {
    this.method = value;
  }

  public String getStatus() {
    return status;
  }

  public void setStatus(String value) {
    this.status = value;
  }

  public String getPurpose() {
    return purpose;
  }

  public void setPurpose(String value) {
    this.purpose = value;
  }

  public Money getFeeAmount() {
    return feeAmount;
  }

  public void setFeeAmount(Money value) {
    this.feeAmount = value;
  }
}
