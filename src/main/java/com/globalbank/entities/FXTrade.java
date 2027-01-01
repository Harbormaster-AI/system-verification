package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.UUID;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

@Node("FXTrade")
public class FXTrade {
  @Id
  @Property("graphId")
  @JsonIgnore
  private String graphId = UUID.randomUUID().toString();

  @org.springframework.data.neo4j.core.schema.Property("tradeReference")
  private String tradeReference;

  @org.springframework.data.neo4j.core.schema.Property("tradeDate")
  private java.time.LocalDate tradeDate;

  @org.springframework.data.neo4j.core.schema.Property("settlementDate")
  private java.time.LocalDate settlementDate;

  @org.springframework.data.neo4j.core.schema.CompositeProperty(converter = MoneyConverter.class)
  private Money amountSold;

  @org.springframework.data.neo4j.core.schema.CompositeProperty(converter = MoneyConverter.class)
  private Money amountBought;

  @org.springframework.data.neo4j.core.schema.Property("rate")
  private String rate;

  @org.springframework.data.neo4j.core.schema.Property("status")
  private String status;

  public FXTrade() {}

  public String getGraphId() {
    return graphId;
  }

  public void setGraphId(String value) {
    graphId = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return graphId == null ? Map.of() : Map.of("self", "/graph/FXTrade/" + graphId);
  }

  public String getTradeReference() {
    return tradeReference;
  }

  public void setTradeReference(String value) {
    this.tradeReference = value;
  }

  public java.time.LocalDate getTradeDate() {
    return tradeDate;
  }

  public void setTradeDate(java.time.LocalDate value) {
    this.tradeDate = value;
  }

  public java.time.LocalDate getSettlementDate() {
    return settlementDate;
  }

  public void setSettlementDate(java.time.LocalDate value) {
    this.settlementDate = value;
  }

  public Money getAmountSold() {
    return amountSold;
  }

  public void setAmountSold(Money value) {
    this.amountSold = value;
  }

  public Money getAmountBought() {
    return amountBought;
  }

  public void setAmountBought(Money value) {
    this.amountBought = value;
  }

  public String getRate() {
    return rate;
  }

  public void setRate(String value) {
    this.rate = value;
  }

  public String getStatus() {
    return status;
  }

  public void setStatus(String value) {
    this.status = value;
  }
}
