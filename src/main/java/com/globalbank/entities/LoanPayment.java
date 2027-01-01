package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.UUID;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

@Node("LoanPayment")
public class LoanPayment {
  @Id
  @Property("graphId")
  @JsonIgnore
  private String graphId = UUID.randomUUID().toString();

  @org.springframework.data.neo4j.core.schema.Property("paymentReference")
  private String paymentReference;

  @org.springframework.data.neo4j.core.schema.CompositeProperty(converter = MoneyConverter.class)
  private Money amount;

  @org.springframework.data.neo4j.core.schema.Property("paymentDate")
  private java.time.LocalDate paymentDate;

  @org.springframework.data.neo4j.core.schema.Property("method")
  private String method;

  @org.springframework.data.neo4j.core.schema.Property("status")
  private String status;

  public LoanPayment() {}

  public String getGraphId() {
    return graphId;
  }

  public void setGraphId(String value) {
    graphId = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return graphId == null ? Map.of() : Map.of("self", "/graph/LoanPayment/" + graphId);
  }

  public String getPaymentReference() {
    return paymentReference;
  }

  public void setPaymentReference(String value) {
    this.paymentReference = value;
  }

  public Money getAmount() {
    return amount;
  }

  public void setAmount(Money value) {
    this.amount = value;
  }

  public java.time.LocalDate getPaymentDate() {
    return paymentDate;
  }

  public void setPaymentDate(java.time.LocalDate value) {
    this.paymentDate = value;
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
}
