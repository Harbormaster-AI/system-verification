package com.globalbank.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "hm_PaymentCard")
public class PaymentCard {
  @Id @JsonIgnore private String id;

  @Valid private CardPAN cardNumber;
  private CardType cardType;
  private CardStatus cardStatus;
  private String embossedName;
  private Integer expiryMonth;
  private Integer expiryYear;
  private CardNetwork network;
  @JsonIgnore private String BankId;

  public String getBankId() {
    return BankId;
  }

  public void setBankId(String value) {
    this.BankId = value;
  }

  @JsonIgnore private String AccountId;

  public String getAccountId() {
    return AccountId;
  }

  public void setAccountId(String value) {
    this.AccountId = value;
  }

  @JsonIgnore private String CustomerId;

  public String getCustomerId() {
    return CustomerId;
  }

  public void setCustomerId(String value) {
    this.CustomerId = value;
  }

  @JsonIgnore private List<String> TransactionsIds = new ArrayList<>();

  public List<String> getTransactionsIds() {
    return TransactionsIds;
  }

  public void setTransactionsIds(List<String> value) {
    this.TransactionsIds = value;
  }

  public PaymentCard() {}

  public String getId() {
    return id;
  }

  public void setId(String value) {
    this.id = value;
  }

  public CardPAN getCardNumber() {
    return cardNumber;
  }

  public void setCardNumber(CardPAN value) {
    this.cardNumber = value;
  }

  public CardType getCardType() {
    return cardType;
  }

  public void setCardType(CardType value) {
    this.cardType = value;
  }

  public CardStatus getCardStatus() {
    return cardStatus;
  }

  public void setCardStatus(CardStatus value) {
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

  public CardNetwork getNetwork() {
    return network;
  }

  public void setNetwork(CardNetwork value) {
    this.network = value;
  }
}
