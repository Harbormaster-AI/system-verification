package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.UUID;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

@Node("Transaction")
public class Transaction {
  @Id
  @Property("graphId")
  @JsonIgnore
  private String graphId = UUID.randomUUID().toString();

  @org.springframework.data.neo4j.core.schema.Property("bookingDate")
  private java.time.LocalDate bookingDate;

  @org.springframework.data.neo4j.core.schema.Property("valueDate")
  private java.time.LocalDate valueDate;

  @org.springframework.data.neo4j.core.schema.CompositeProperty(converter = MoneyConverter.class)
  private Money amount;

  @org.springframework.data.neo4j.core.schema.Property("direction")
  private String direction;

  @org.springframework.data.neo4j.core.schema.Property("transactionType")
  private String transactionType;

  @org.springframework.data.neo4j.core.schema.Property("status")
  private String status;

  @org.springframework.data.neo4j.core.schema.Property("description")
  private String description;

  @org.springframework.data.neo4j.core.schema.Property("channel")
  private String channel;

  public Transaction() {}

  public String getGraphId() {
    return graphId;
  }

  public void setGraphId(String value) {
    graphId = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return graphId == null ? Map.of() : Map.of("self", "/graph/Transaction/" + graphId);
  }

  public java.time.LocalDate getBookingDate() {
    return bookingDate;
  }

  public void setBookingDate(java.time.LocalDate value) {
    this.bookingDate = value;
  }

  public java.time.LocalDate getValueDate() {
    return valueDate;
  }

  public void setValueDate(java.time.LocalDate value) {
    this.valueDate = value;
  }

  public Money getAmount() {
    return amount;
  }

  public void setAmount(Money value) {
    this.amount = value;
  }

  public String getDirection() {
    return direction;
  }

  public void setDirection(String value) {
    this.direction = value;
  }

  public String getTransactionType() {
    return transactionType;
  }

  public void setTransactionType(String value) {
    this.transactionType = value;
  }

  public String getStatus() {
    return status;
  }

  public void setStatus(String value) {
    this.status = value;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String value) {
    this.description = value;
  }

  public String getChannel() {
    return channel;
  }

  public void setChannel(String value) {
    this.channel = value;
  }
}
