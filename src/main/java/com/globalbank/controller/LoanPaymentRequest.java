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
public class LoanPaymentRequest {
  private final Set<String> present = new HashSet<>();

  private String paymentReference;

  @JsonSetter("paymentReference")
  public void setPaymentReference(String value) {
    this.paymentReference = value;
    present.add("paymentReference");
  }

  public String getPaymentReference() {
    return paymentReference;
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

  private LocalDate paymentDate;

  @JsonSetter("paymentDate")
  public void setPaymentDate(LocalDate value) {
    this.paymentDate = value;
    present.add("paymentDate");
  }

  public LocalDate getPaymentDate() {
    return paymentDate;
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

  public boolean has(String field) {
    return present.contains(field);
  }

  public void validate(boolean create) {
    if (create) {
      if (!present.contains("paymentReference"))
        throw new IllegalArgumentException("paymentReference is required");
      if (!present.contains("amount")) throw new IllegalArgumentException("amount is required");
      if (!present.contains("paymentDate"))
        throw new IllegalArgumentException("paymentDate is required");
      if (!present.contains("method")) throw new IllegalArgumentException("method is required");
      if (!present.contains("status")) throw new IllegalArgumentException("status is required");
    }
  }
}
