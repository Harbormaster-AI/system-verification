package com.globalbank.controller;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.globalbank.model.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;

@JsonIgnoreProperties(ignoreUnknown = false)
public class PaymentCardRequest {
  private final Set<String> present = new HashSet<>();

  @Valid private CardPAN cardNumber;

  @JsonSetter("cardNumber")
  public void setCardNumber(CardPAN value) {
    this.cardNumber = value;
    present.add("cardNumber");
  }

  public CardPAN getCardNumber() {
    return cardNumber;
  }

  private CardType cardType;

  @JsonSetter("cardType")
  public void setCardType(CardType value) {
    this.cardType = value;
    present.add("cardType");
  }

  public CardType getCardType() {
    return cardType;
  }

  private CardStatus cardStatus;

  @JsonSetter("cardStatus")
  public void setCardStatus(CardStatus value) {
    this.cardStatus = value;
    present.add("cardStatus");
  }

  public CardStatus getCardStatus() {
    return cardStatus;
  }

  private String embossedName;

  @JsonSetter("embossedName")
  public void setEmbossedName(String value) {
    this.embossedName = value;
    present.add("embossedName");
  }

  public String getEmbossedName() {
    return embossedName;
  }

  private Integer expiryMonth;

  @JsonSetter("expiryMonth")
  public void setExpiryMonth(Integer value) {
    this.expiryMonth = value;
    present.add("expiryMonth");
  }

  public Integer getExpiryMonth() {
    return expiryMonth;
  }

  private Integer expiryYear;

  @JsonSetter("expiryYear")
  public void setExpiryYear(Integer value) {
    this.expiryYear = value;
    present.add("expiryYear");
  }

  public Integer getExpiryYear() {
    return expiryYear;
  }

  private CardNetwork network;

  @JsonSetter("network")
  public void setNetwork(CardNetwork value) {
    this.network = value;
    present.add("network");
  }

  public CardNetwork getNetwork() {
    return network;
  }

  public boolean has(String field) {
    return present.contains(field);
  }

  public void validate(boolean create) {
    if (create) {
      if (!present.contains("cardNumber"))
        throw new IllegalArgumentException("cardNumber is required");
      if (!present.contains("cardType")) throw new IllegalArgumentException("cardType is required");
      if (!present.contains("cardStatus"))
        throw new IllegalArgumentException("cardStatus is required");
      if (!present.contains("embossedName"))
        throw new IllegalArgumentException("embossedName is required");
      if (!present.contains("expiryMonth"))
        throw new IllegalArgumentException("expiryMonth is required");
      if (!present.contains("expiryYear"))
        throw new IllegalArgumentException("expiryYear is required");
      if (!present.contains("network")) throw new IllegalArgumentException("network is required");
    }
  }
}
