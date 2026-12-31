package com.globalbank.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "hm_ExchangeRate")
public class ExchangeRate {
  @Id @JsonIgnore private String id;

  private String baseCurrency;
  private String counterCurrency;
  private BigDecimal rate;
  private LocalDate asOf;
  private String source;
  @JsonIgnore private String BankId;

  public String getBankId() {
    return BankId;
  }

  public void setBankId(String value) {
    this.BankId = value;
  }

  @JsonIgnore private List<String> FxTradesIds = new ArrayList<>();

  public List<String> getFxTradesIds() {
    return FxTradesIds;
  }

  public void setFxTradesIds(List<String> value) {
    this.FxTradesIds = value;
  }

  public ExchangeRate() {}

  public String getId() {
    return id;
  }

  public void setId(String value) {
    this.id = value;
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

  public BigDecimal getRate() {
    return rate;
  }

  public void setRate(BigDecimal value) {
    this.rate = value;
  }

  public LocalDate getAsOf() {
    return asOf;
  }

  public void setAsOf(LocalDate value) {
    this.asOf = value;
  }

  public String getSource() {
    return source;
  }

  public void setSource(String value) {
    this.source = value;
  }
}
