package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.UUID;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

@Node("AccountStatement")
public class AccountStatement {
  @Id
  @Property("graphId")
  @JsonIgnore
  private String graphId = UUID.randomUUID().toString();

  @org.springframework.data.neo4j.core.schema.Property("statementNumber")
  private String statementNumber;

  @org.springframework.data.neo4j.core.schema.Property("periodStart")
  private java.time.LocalDate periodStart;

  @org.springframework.data.neo4j.core.schema.Property("periodEnd")
  private java.time.LocalDate periodEnd;

  @org.springframework.data.neo4j.core.schema.CompositeProperty(converter = MoneyConverter.class)
  private Money openingBalance;

  @org.springframework.data.neo4j.core.schema.CompositeProperty(converter = MoneyConverter.class)
  private Money closingBalance;

  @org.springframework.data.neo4j.core.schema.Property("deliveryMethod")
  private String deliveryMethod;

  public AccountStatement() {}

  public String getGraphId() {
    return graphId;
  }

  public void setGraphId(String value) {
    graphId = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return graphId == null ? Map.of() : Map.of("self", "/graph/AccountStatement/" + graphId);
  }

  public String getStatementNumber() {
    return statementNumber;
  }

  public void setStatementNumber(String value) {
    this.statementNumber = value;
  }

  public java.time.LocalDate getPeriodStart() {
    return periodStart;
  }

  public void setPeriodStart(java.time.LocalDate value) {
    this.periodStart = value;
  }

  public java.time.LocalDate getPeriodEnd() {
    return periodEnd;
  }

  public void setPeriodEnd(java.time.LocalDate value) {
    this.periodEnd = value;
  }

  public Money getOpeningBalance() {
    return openingBalance;
  }

  public void setOpeningBalance(Money value) {
    this.openingBalance = value;
  }

  public Money getClosingBalance() {
    return closingBalance;
  }

  public void setClosingBalance(Money value) {
    this.closingBalance = value;
  }

  public String getDeliveryMethod() {
    return deliveryMethod;
  }

  public void setDeliveryMethod(String value) {
    this.deliveryMethod = value;
  }
}
