package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.UUID;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

@Node("ExchangeRate")
public class ExchangeRate {
  @Id
  @Property("graphId")
  @JsonIgnore
  private String graphId = UUID.randomUUID().toString();

  @org.springframework.data.neo4j.core.schema.Property("baseCurrency")
  private String baseCurrency;

  @org.springframework.data.neo4j.core.schema.Property("counterCurrency")
  private String counterCurrency;

  @org.springframework.data.neo4j.core.schema.Property("rate")
  private String rate;

  @org.springframework.data.neo4j.core.schema.Property("asOf")
  private java.time.LocalDate asOf;

  @org.springframework.data.neo4j.core.schema.Property("source")
  private String source;

  public ExchangeRate() {}

  public String getGraphId() {
    return graphId;
  }

  public void setGraphId(String value) {
    graphId = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return graphId == null ? Map.of() : Map.of("self", "/graph/ExchangeRate/" + graphId);
  }

  public String getBaseCurrency() {
    return baseCurrency;
  }

  public void setBaseCurrency(String value) {
    this.baseCurrency = value;
  }

  public String getCounterCurrency() {
    return counterCurrency;
  }

  public void setCounterCurrency(String value) {
    this.counterCurrency = value;
  }

  public String getRate() {
    return rate;
  }

  public void setRate(String value) {
    this.rate = value;
  }

  public java.time.LocalDate getAsOf() {
    return asOf;
  }

  public void setAsOf(java.time.LocalDate value) {
    this.asOf = value;
  }

  public String getSource() {
    return source;
  }

  public void setSource(String value) {
    this.source = value;
  }
}
