package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.UUID;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

@Node("PaymentCard")
public class PaymentCard {
  @Id
  @Property("graphId")
  @JsonIgnore
  private String graphId = UUID.randomUUID().toString();

  @org.springframework.data.neo4j.core.schema.CompositeProperty(converter = CardPANConverter.class)
  private CardPAN cardNumber;

  @org.springframework.data.neo4j.core.schema.Property("cardType")
  private String cardType;

  @org.springframework.data.neo4j.core.schema.Property("cardStatus")
  private String cardStatus;

  @org.springframework.data.neo4j.core.schema.Property("embossedName")
  private String embossedName;

  @org.springframework.data.neo4j.core.schema.Property("expiryMonth")
  private Integer expiryMonth;

  @org.springframework.data.neo4j.core.schema.Property("expiryYear")
  private Integer expiryYear;

  @org.springframework.data.neo4j.core.schema.Property("network")
  private String network;

  public PaymentCard() {}

  public String getGraphId() {
    return graphId;
  }

  public void setGraphId(String value) {
    graphId = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return graphId == null ? Map.of() : Map.of("self", "/graph/PaymentCard/" + graphId);
  }

  public CardPAN getCardNumber() {
    return cardNumber;
  }

  public void setCardNumber(CardPAN value) {
    this.cardNumber = value;
  }

  public String getCardType() {
    return cardType;
  }

  public void setCardType(String value) {
    this.cardType = value;
  }

  public String getCardStatus() {
    return cardStatus;
  }

  public void setCardStatus(String value) {
    this.cardStatus = value;
  }

  public String getEmbossedName() {
    return embossedName;
  }

  public void setEmbossedName(String value) {
    this.embossedName = value;
  }

  public Integer getExpiryMonth() {
    return expiryMonth;
  }

  public void setExpiryMonth(Integer value) {
    this.expiryMonth = value;
  }

  public Integer getExpiryYear() {
    return expiryYear;
  }

  public void setExpiryYear(Integer value) {
    this.expiryYear = value;
  }

  public String getNetwork() {
    return network;
  }

  public void setNetwork(String value) {
    this.network = value;
  }
}
