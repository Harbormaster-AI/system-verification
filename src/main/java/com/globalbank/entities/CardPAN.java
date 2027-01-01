package com.globalbank.entities;

public class CardPAN {
  @org.springframework.data.neo4j.core.schema.Property("value")
  private String value;

  public CardPAN() {}

  public String getValue() {
    return value;
  }

  public void setValue(String value) {
    this.value = value;
  }
}
