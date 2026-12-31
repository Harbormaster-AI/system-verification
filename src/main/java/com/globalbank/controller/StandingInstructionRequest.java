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
public class StandingInstructionRequest {
  private final Set<String> present = new HashSet<>();

  private String instructionId;

  @JsonSetter("instructionId")
  public void setInstructionId(String value) {
    this.instructionId = value;
    present.add("instructionId");
  }

  public String getInstructionId() {
    return instructionId;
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

  private StandingInstructionFrequency frequency;

  @JsonSetter("frequency")
  public void setFrequency(StandingInstructionFrequency value) {
    this.frequency = value;
    present.add("frequency");
  }

  public StandingInstructionFrequency getFrequency() {
    return frequency;
  }

  private LocalDate nextExecutionDate;

  @JsonSetter("nextExecutionDate")
  public void setNextExecutionDate(LocalDate value) {
    this.nextExecutionDate = value;
    present.add("nextExecutionDate");
  }

  public LocalDate getNextExecutionDate() {
    return nextExecutionDate;
  }

  private StandingInstructionStatus status;

  @JsonSetter("status")
  public void setStatus(StandingInstructionStatus value) {
    this.status = value;
    present.add("status");
  }

  public StandingInstructionStatus getStatus() {
    return status;
  }

  public boolean has(String field) {
    return present.contains(field);
  }

  public void validate(boolean create) {
    if (create) {
      if (!present.contains("instructionId"))
        throw new IllegalArgumentException("instructionId is required");
      if (!present.contains("amount")) throw new IllegalArgumentException("amount is required");
      if (!present.contains("frequency"))
        throw new IllegalArgumentException("frequency is required");
      if (!present.contains("nextExecutionDate"))
        throw new IllegalArgumentException("nextExecutionDate is required");
      if (!present.contains("status")) throw new IllegalArgumentException("status is required");
    }
  }
}
