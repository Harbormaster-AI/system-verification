package com.globalbank.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "hm_StandingInstruction")
public class StandingInstruction {
  @Id @JsonIgnore private String id;

  private String instructionId;
  @Valid private Money amount;
  private StandingInstructionFrequency frequency;
  private LocalDate nextExecutionDate;
  private StandingInstructionStatus status;
  @JsonIgnore private String AccountId;

  public String getAccountId() {
    return AccountId;
  }

  public void setAccountId(String value) {
    this.AccountId = value;
  }

  @JsonIgnore private String BeneficiaryId;

  public String getBeneficiaryId() {
    return BeneficiaryId;
  }

  public void setBeneficiaryId(String value) {
    this.BeneficiaryId = value;
  }

  public StandingInstruction() {}

  public String getId() {
    return id;
  }

  public void setId(String value) {
    this.id = value;
  }

  public String getInstructionId() {
    return instructionId;
  }

  public void setInstructionId(String value) {
    this.instructionId = value;
  }

  public Money getAmount() {
    return amount;
  }

  public void setAmount(Money value) {
    this.amount = value;
  }

  public StandingInstructionFrequency getFrequency() {
    return frequency;
  }

  public void setFrequency(StandingInstructionFrequency value) {
    this.frequency = value;
  }

  public LocalDate getNextExecutionDate() {
    return nextExecutionDate;
  }

  public void setNextExecutionDate(LocalDate value) {
    this.nextExecutionDate = value;
  }

  public StandingInstructionStatus getStatus() {
    return status;
  }

  public void setStatus(StandingInstructionStatus value) {
    this.status = value;
  }
}
