package com.globalbank.entities;

public class Money {
  @org.springframework.data.neo4j.core.schema.Property("amount")
  private String amount;

  @org.springframework.data.neo4j.core.schema.Property("currency")
  private String currency;

  public Money() {}

  public String getAmount() {
    return amount;
  }

  public void setAmount(String value) {
    this.amount = value;
  }

  public String getCurrency() {
    return currency;
  }

  public void setCurrency(String value) {
    this.currency = value;
  }
}
