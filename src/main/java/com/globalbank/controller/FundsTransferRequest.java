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
public class FundsTransferRequest {
  private final Set<String> present = new HashSet<>();

  private String transferReference;

  @JsonSetter("transferReference")
  public void setTransferReference(String value) {
    this.transferReference = value;
    present.add("transferReference");
  }

  public String getTransferReference() {
    return transferReference;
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

  private LocalDate requestedDate;

  @JsonSetter("requestedDate")
  public void setRequestedDate(LocalDate value) {
    this.requestedDate = value;
    present.add("requestedDate");
  }

  public LocalDate getRequestedDate() {
    return requestedDate;
  }

  private LocalDate executionDate;

  @JsonSetter("executionDate")
  public void setExecutionDate(LocalDate value) {
    this.executionDate = value;
    present.add("executionDate");
  }

  public LocalDate getExecutionDate() {
    return executionDate;
  }

  private PaymentMethod method;

  @JsonSetter("method")
  public void setMethod(PaymentMethod value) {
    this.method = value;
    present.add("method");
  }

  public PaymentMethod getMethod() {
    return method;
  }

  private PaymentStatus status;

  @JsonSetter("status")
  public void setStatus(PaymentStatus value) {
    this.status = value;
    present.add("status");
  }

  public PaymentStatus getStatus() {
    return status;
  }

  private String purpose;

  @JsonSetter("purpose")
  public void setPurpose(String value) {
    this.purpose = value;
    present.add("purpose");
  }

  public String getPurpose() {
    return purpose;
  }

  @Valid private Money feeAmount;

  @JsonSetter("feeAmount")
  public void setFeeAmount(Money value) {
    this.feeAmount = value;
    present.add("feeAmount");
  }

  public Money getFeeAmount() {
    return feeAmount;
  }

  public boolean has(String field) {
    return present.contains(field);
  }

  public void validate(boolean create) {
    if (create) {
      if (!present.contains("transferReference"))
        throw new IllegalArgumentException("transferReference is required");
      if (!present.contains("amount")) throw new IllegalArgumentException("amount is required");
      if (!present.contains("requestedDate"))
        throw new IllegalArgumentException("requestedDate is required");
      if (!present.contains("executionDate"))
        throw new IllegalArgumentException("executionDate is required");
      if (!present.contains("method")) throw new IllegalArgumentException("method is required");
      if (!present.contains("status")) throw new IllegalArgumentException("status is required");
      if (!present.contains("purpose")) throw new IllegalArgumentException("purpose is required");
      if (!present.contains("feeAmount"))
        throw new IllegalArgumentException("feeAmount is required");
    }
  }
}
