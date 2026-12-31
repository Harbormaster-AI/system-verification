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
public class AccountStatementRequest {
  private final Set<String> present = new HashSet<>();

  private String statementNumber;

  @JsonSetter("statementNumber")
  public void setStatementNumber(String value) {
    this.statementNumber = value;
    present.add("statementNumber");
  }

  public String getStatementNumber() {
    return statementNumber;
  }

  private LocalDate periodStart;

  @JsonSetter("periodStart")
  public void setPeriodStart(LocalDate value) {
    this.periodStart = value;
    present.add("periodStart");
  }

  public LocalDate getPeriodStart() {
    return periodStart;
  }

  private LocalDate periodEnd;

  @JsonSetter("periodEnd")
  public void setPeriodEnd(LocalDate value) {
    this.periodEnd = value;
    present.add("periodEnd");
  }

  public LocalDate getPeriodEnd() {
    return periodEnd;
  }

  @Valid private Money openingBalance;

  @JsonSetter("openingBalance")
  public void setOpeningBalance(Money value) {
    this.openingBalance = value;
    present.add("openingBalance");
  }

  public Money getOpeningBalance() {
    return openingBalance;
  }

  @Valid private Money closingBalance;

  @JsonSetter("closingBalance")
  public void setClosingBalance(Money value) {
    this.closingBalance = value;
    present.add("closingBalance");
  }

  public Money getClosingBalance() {
    return closingBalance;
  }

  private StatementDeliveryMethod deliveryMethod;

  @JsonSetter("deliveryMethod")
  public void setDeliveryMethod(StatementDeliveryMethod value) {
    this.deliveryMethod = value;
    present.add("deliveryMethod");
  }

  public StatementDeliveryMethod getDeliveryMethod() {
    return deliveryMethod;
  }

  public boolean has(String field) {
    return present.contains(field);
  }

  public void validate(boolean create) {
    if (create) {
      if (!present.contains("statementNumber"))
        throw new IllegalArgumentException("statementNumber is required");
      if (!present.contains("periodStart"))
        throw new IllegalArgumentException("periodStart is required");
      if (!present.contains("periodEnd"))
        throw new IllegalArgumentException("periodEnd is required");
      if (!present.contains("openingBalance"))
        throw new IllegalArgumentException("openingBalance is required");
      if (!present.contains("closingBalance"))
        throw new IllegalArgumentException("closingBalance is required");
      if (!present.contains("deliveryMethod"))
        throw new IllegalArgumentException("deliveryMethod is required");
    }
  }
}
