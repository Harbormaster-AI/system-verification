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
public class TransactionRequest {
  private final Set<String> present = new HashSet<>();

  private LocalDate bookingDate;

  @JsonSetter("bookingDate")
  public void setBookingDate(LocalDate value) {
    this.bookingDate = value;
    present.add("bookingDate");
  }

  public LocalDate getBookingDate() {
    return bookingDate;
  }

  private LocalDate valueDate;

  @JsonSetter("valueDate")
  public void setValueDate(LocalDate value) {
    this.valueDate = value;
    present.add("valueDate");
  }

  public LocalDate getValueDate() {
    return valueDate;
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

  private TransactionDirection direction;

  @JsonSetter("direction")
  public void setDirection(TransactionDirection value) {
    this.direction = value;
    present.add("direction");
  }

  public TransactionDirection getDirection() {
    return direction;
  }

  private TransactionType transactionType;

  @JsonSetter("transactionType")
  public void setTransactionType(TransactionType value) {
    this.transactionType = value;
    present.add("transactionType");
  }

  public TransactionType getTransactionType() {
    return transactionType;
  }

  private TransactionStatus status;

  @JsonSetter("status")
  public void setStatus(TransactionStatus value) {
    this.status = value;
    present.add("status");
  }

  public TransactionStatus getStatus() {
    return status;
  }

  private String description;

  @JsonSetter("description")
  public void setDescription(String value) {
    this.description = value;
    present.add("description");
  }

  public String getDescription() {
    return description;
  }

  private ChannelType channel;

  @JsonSetter("channel")
  public void setChannel(ChannelType value) {
    this.channel = value;
    present.add("channel");
  }

  public ChannelType getChannel() {
    return channel;
  }

  public boolean has(String field) {
    return present.contains(field);
  }

  public void validate(boolean create) {
    if (create) {
      if (!present.contains("bookingDate"))
        throw new IllegalArgumentException("bookingDate is required");
      if (!present.contains("valueDate"))
        throw new IllegalArgumentException("valueDate is required");
      if (!present.contains("amount")) throw new IllegalArgumentException("amount is required");
      if (!present.contains("direction"))
        throw new IllegalArgumentException("direction is required");
      if (!present.contains("transactionType"))
        throw new IllegalArgumentException("transactionType is required");
      if (!present.contains("status")) throw new IllegalArgumentException("status is required");
      if (!present.contains("description"))
        throw new IllegalArgumentException("description is required");
      if (!present.contains("channel")) throw new IllegalArgumentException("channel is required");
    }
  }
}
