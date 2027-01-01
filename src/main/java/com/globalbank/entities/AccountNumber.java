package com.globalbank.entities;

public class AccountNumber {
  @org.springframework.data.neo4j.core.schema.Property("value")
  private String value;

  public AccountNumber() {}

  public String getValue() {
    return value;
  }

  public void setValue(String value) {
    this.value = value;
  }
}
