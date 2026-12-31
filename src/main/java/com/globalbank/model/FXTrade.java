package com.globalbank.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "hm_FXTrade")
public class FXTrade {
  @Id @JsonIgnore private String id;

  private String tradeReference;
  private LocalDate tradeDate;
  private LocalDate settlementDate;
  @Valid private Money amountSold;
  @Valid private Money amountBought;
  private BigDecimal rate;
  private TradeStatus status;
  @JsonIgnore private String CustomerId;

  public String getCustomerId() {
    return CustomerId;
  }

  public void setCustomerId(String value) {
    this.CustomerId = value;
  }

  @JsonIgnore private String BankId;

  public String getBankId() {
    return BankId;
  }

  public void setBankId(String value) {
    this.BankId = value;
  }

  @JsonIgnore private String ExchangeRateId;

  public String getExchangeRateId() {
    return ExchangeRateId;
  }

  public void setExchangeRateId(String value) {
    this.ExchangeRateId = value;
  }

  @JsonIgnore private String SourceAccountId;

  public String getSourceAccountId() {
    return SourceAccountId;
  }

  public void setSourceAccountId(String value) {
    this.SourceAccountId = value;
  }

  @JsonIgnore private String DestinationAccountId;

  public String getDestinationAccountId() {
    return DestinationAccountId;
  }

  public void setDestinationAccountId(String value) {
    this.DestinationAccountId = value;
  }

  @JsonIgnore private String TransactionId;

  public String getTransactionId() {
    return TransactionId;
  }

  public void setTransactionId(String value) {
    this.TransactionId = value;
  }

  public FXTrade() {}

  public String getId() {
    return id;
  }

  public void setId(String value) {
    this.id = value;
  }

  public String getTradeReference() {
    return tradeReference;
  }

  public void setTradeReference(String value) {
    this.tradeReference = value;
  }

  public LocalDate getTradeDate() {
    return tradeDate;
  }

  public void setTradeDate(LocalDate value) {
    this.tradeDate = value;
  }

  public LocalDate getSettlementDate() {
    return settlementDate;
  }

  public void setSettlementDate(LocalDate value) {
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

  public BigDecimal getRate() {
    return rate;
  }

  public void setRate(BigDecimal value) {
    this.rate = value;
  }

  public TradeStatus getStatus() {
    return status;
  }

  public void setStatus(TradeStatus value) {
    this.status = value;
  }
}
