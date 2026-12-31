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
public class FXTradeRequest {
  private final Set<String> present = new HashSet<>();

  private String tradeReference;

  @JsonSetter("tradeReference")
  public void setTradeReference(String value) {
    this.tradeReference = value;
    present.add("tradeReference");
  }

  public String getTradeReference() {
    return tradeReference;
  }

  private LocalDate tradeDate;

  @JsonSetter("tradeDate")
  public void setTradeDate(LocalDate value) {
    this.tradeDate = value;
    present.add("tradeDate");
  }

  public LocalDate getTradeDate() {
    return tradeDate;
  }

  private LocalDate settlementDate;

  @JsonSetter("settlementDate")
  public void setSettlementDate(LocalDate value) {
    this.settlementDate = value;
    present.add("settlementDate");
  }

  public LocalDate getSettlementDate() {
    return settlementDate;
  }

  @Valid private Money amountSold;

  @JsonSetter("amountSold")
  public void setAmountSold(Money value) {
    this.amountSold = value;
    present.add("amountSold");
  }

  public Money getAmountSold() {
    return amountSold;
  }

  @Valid private Money amountBought;

  @JsonSetter("amountBought")
  public void setAmountBought(Money value) {
    this.amountBought = value;
    present.add("amountBought");
  }

  public Money getAmountBought() {
    return amountBought;
  }

  private BigDecimal rate;

  @JsonSetter("rate")
  public void setRate(BigDecimal value) {
    this.rate = value;
    present.add("rate");
  }

  public BigDecimal getRate() {
    return rate;
  }

  private TradeStatus status;

  @JsonSetter("status")
  public void setStatus(TradeStatus value) {
    this.status = value;
    present.add("status");
  }

  public TradeStatus getStatus() {
    return status;
  }

  public boolean has(String field) {
    return present.contains(field);
  }

  public void validate(boolean create) {
    if (create) {
      if (!present.contains("tradeReference"))
        throw new IllegalArgumentException("tradeReference is required");
      if (!present.contains("tradeDate"))
        throw new IllegalArgumentException("tradeDate is required");
      if (!present.contains("settlementDate"))
        throw new IllegalArgumentException("settlementDate is required");
      if (!present.contains("amountSold"))
        throw new IllegalArgumentException("amountSold is required");
      if (!present.contains("amountBought"))
        throw new IllegalArgumentException("amountBought is required");
      if (!present.contains("rate")) throw new IllegalArgumentException("rate is required");
      if (!present.contains("status")) throw new IllegalArgumentException("status is required");
    }
  }
}
