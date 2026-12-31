package com.globalbank.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "hm_Transaction")
public class Transaction {
  @Id @JsonIgnore private String id;

  private LocalDate bookingDate;
  private LocalDate valueDate;
  @Valid private Money amount;
  private TransactionDirection direction;
  private TransactionType transactionType;
  private TransactionStatus status;
  private String description;
  private ChannelType channel;
  @JsonIgnore private String AccountId;

  public String getAccountId() {
    return AccountId;
  }

  public void setAccountId(String value) {
    this.AccountId = value;
  }

  @JsonIgnore private String ExternalCounterpartyId;

  public String getExternalCounterpartyId() {
    return ExternalCounterpartyId;
  }

  public void setExternalCounterpartyId(String value) {
    this.ExternalCounterpartyId = value;
  }

  @JsonIgnore private String PaymentCardId;

  public String getPaymentCardId() {
    return PaymentCardId;
  }

  public void setPaymentCardId(String value) {
    this.PaymentCardId = value;
  }

  @JsonIgnore private String FundsTransferId;

  public String getFundsTransferId() {
    return FundsTransferId;
  }

  public void setFundsTransferId(String value) {
    this.FundsTransferId = value;
  }

  @JsonIgnore private String FxTradeId;

  public String getFxTradeId() {
    return FxTradeId;
  }

  public void setFxTradeId(String value) {
    this.FxTradeId = value;
  }

  @JsonIgnore private String DisputeId;

  public String getDisputeId() {
    return DisputeId;
  }

  public void setDisputeId(String value) {
    this.DisputeId = value;
  }

  public Transaction() {}

  public String getId() {
    return id;
  }

  public void setId(String value) {
    this.id = value;
  }

  public LocalDate getBookingDate() {
    return bookingDate;
  }

  public void setBookingDate(LocalDate value) {
    this.bookingDate = value;
  }

  public LocalDate getValueDate() {
    return valueDate;
  }

  public void setValueDate(LocalDate value) {
    this.valueDate = value;
  }

  public Money getAmount() {
    return amount;
  }

  public void setAmount(Money value) {
    this.amount = value;
  }

  public TransactionDirection getDirection() {
    return direction;
  }

  public void setDirection(TransactionDirection value) {
    this.direction = value;
  }

  public TransactionType getTransactionType() {
    return transactionType;
  }

  public void setTransactionType(TransactionType value) {
    this.transactionType = value;
  }

  public TransactionStatus getStatus() {
    return status;
  }

  public void setStatus(TransactionStatus value) {
    this.status = value;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String value) {
    this.description = value;
  }

  public ChannelType getChannel() {
    return channel;
  }

  public void setChannel(ChannelType value) {
    this.channel = value;
  }
}
