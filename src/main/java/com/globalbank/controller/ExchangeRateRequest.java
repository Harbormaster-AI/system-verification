package com.globalbank.controller;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.globalbank.model.*;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;

@JsonIgnoreProperties(ignoreUnknown = false)
public class ExchangeRateRequest {
  private final Set<String> present = new HashSet<>();

  private String baseCurrency;

  @JsonSetter("baseCurrency")
  public void setBaseCurrency(String value) {
    this.baseCurrency = value;
    present.add("baseCurrency");
  }

  public String getBaseCurrency() {
    return baseCurrency;
  }

  private String counterCurrency;

  @JsonSetter("counterCurrency")
  public void setCounterCurrency(String value) {
    this.counterCurrency = value;
    present.add("counterCurrency");
  }

  public String getCounterCurrency() {
    return counterCurrency;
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

  private LocalDate asOf;

  @JsonSetter("asOf")
  public void setAsOf(LocalDate value) {
    this.asOf = value;
    present.add("asOf");
  }

  public LocalDate getAsOf() {
    return asOf;
  }

  private String source;

  @JsonSetter("source")
  public void setSource(String value) {
    this.source = value;
    present.add("source");
  }

  public String getSource() {
    return source;
  }

  public boolean has(String field) {
    return present.contains(field);
  }

  public void validate(boolean create) {
    if (create) {
      if (!present.contains("baseCurrency"))
        throw new IllegalArgumentException("baseCurrency is required");
      if (!present.contains("counterCurrency"))
        throw new IllegalArgumentException("counterCurrency is required");
      if (!present.contains("rate")) throw new IllegalArgumentException("rate is required");
      if (!present.contains("asOf")) throw new IllegalArgumentException("asOf is required");
      if (!present.contains("source")) throw new IllegalArgumentException("source is required");
    }
  }
}
