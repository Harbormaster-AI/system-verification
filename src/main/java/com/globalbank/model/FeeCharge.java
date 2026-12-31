package com.globalbank.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "hm_FeeCharge")
public class FeeCharge {
  @Id @JsonIgnore private String id;

  private String feeCode;
  private FeeType feeType;
  @Valid private Money amount;
  private LocalDate appliedOn;
  @JsonIgnore private String AccountId;

  public String getAccountId() {
    return AccountId;
  }

  public void setAccountId(String value) {
    this.AccountId = value;
  }

  @JsonIgnore private String LoanAccountId;

  public String getLoanAccountId() {
    return LoanAccountId;
  }

  public void setLoanAccountId(String value) {
    this.LoanAccountId = value;
  }

  public FeeCharge() {}

  public String getId() {
    return id;
  }

  public void setId(String value) {
    this.id = value;
  }

  public String getFeeCode() {
    return feeCode;
  }

  public void setFeeCode(String value) {
    this.feeCode = value;
  }

  public FeeType getFeeType() {
    return feeType;
  }

  public void setFeeType(FeeType value) {
    this.feeType = value;
  }

  public Money getAmount() {
    return amount;
  }

  public void setAmount(Money value) {
    this.amount = value;
  }

  public LocalDate getAppliedOn() {
    return appliedOn;
  }

  public void setAppliedOn(LocalDate value) {
    this.appliedOn = value;
  }
}
