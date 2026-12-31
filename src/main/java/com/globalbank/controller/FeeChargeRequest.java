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
public class FeeChargeRequest {
  private final Set<String> present = new HashSet<>();

  private String feeCode;

  @JsonSetter("feeCode")
  public void setFeeCode(String value) {
    this.feeCode = value;
    present.add("feeCode");
  }

  public String getFeeCode() {
    return feeCode;
  }

  private FeeType feeType;

  @JsonSetter("feeType")
  public void setFeeType(FeeType value) {
    this.feeType = value;
    present.add("feeType");
  }

  public FeeType getFeeType() {
    return feeType;
  }

  @Valid private Money amount;

  @JsonSetter("amount")
  public void setAmount(Money value) {
    this.amount = value;
    present.add("amount");
  }

  public Money getAmount() {
    return amount;
  }

  private LocalDate appliedOn;

  @JsonSetter("appliedOn")
  public void setAppliedOn(LocalDate value) {
    this.appliedOn = value;
    present.add("appliedOn");
  }

  public LocalDate getAppliedOn() {
    return appliedOn;
  }

  public boolean has(String field) {
    return present.contains(field);
  }

  public void validate(boolean create) {
    if (create) {
      if (!present.contains("feeCode")) throw new IllegalArgumentException("feeCode is required");
      if (!present.contains("feeType")) throw new IllegalArgumentException("feeType is required");
      if (!present.contains("amount")) throw new IllegalArgumentException("amount is required");
      if (!present.contains("appliedOn"))
        throw new IllegalArgumentException("appliedOn is required");
    }
  }
}
