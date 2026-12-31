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
public class LoanAccountRequest {
  private final Set<String> present = new HashSet<>();

  private String loanNumber;

  @JsonSetter("loanNumber")
  public void setLoanNumber(String value) {
    this.loanNumber = value;
    present.add("loanNumber");
  }

  public String getLoanNumber() {
    return loanNumber;
  }

  private LoanType loanType;

  @JsonSetter("loanType")
  public void setLoanType(LoanType value) {
    this.loanType = value;
    present.add("loanType");
  }

  public LoanType getLoanType() {
    return loanType;
  }

  @Valid private Money principalAmount;

  @JsonSetter("principalAmount")
  public void setPrincipalAmount(Money value) {
    this.principalAmount = value;
    present.add("principalAmount");
  }

  public Money getPrincipalAmount() {
    return principalAmount;
  }

  @Valid private Money outstandingPrincipal;

  @JsonSetter("outstandingPrincipal")
  public void setOutstandingPrincipal(Money value) {
    this.outstandingPrincipal = value;
    present.add("outstandingPrincipal");
  }

  public Money getOutstandingPrincipal() {
    return outstandingPrincipal;
  }

  @Valid private Percentage interestRate;

  @JsonSetter("interestRate")
  public void setInterestRate(Percentage value) {
    this.interestRate = value;
    present.add("interestRate");
  }

  public Percentage getInterestRate() {
    return interestRate;
  }

  private RateType rateType;

  @JsonSetter("rateType")
  public void setRateType(RateType value) {
    this.rateType = value;
    present.add("rateType");
  }

  public RateType getRateType() {
    return rateType;
  }

  private InterestCompounding compounding;

  @JsonSetter("compounding")
  public void setCompounding(InterestCompounding value) {
    this.compounding = value;
    present.add("compounding");
  }

  public InterestCompounding getCompounding() {
    return compounding;
  }

  private LoanStatus status;

  @JsonSetter("status")
  public void setStatus(LoanStatus value) {
    this.status = value;
    present.add("status");
  }

  public LoanStatus getStatus() {
    return status;
  }

  private LocalDate originationDate;

  @JsonSetter("originationDate")
  public void setOriginationDate(LocalDate value) {
    this.originationDate = value;
    present.add("originationDate");
  }

  public LocalDate getOriginationDate() {
    return originationDate;
  }

  private LocalDate maturityDate;

  @JsonSetter("maturityDate")
  public void setMaturityDate(LocalDate value) {
    this.maturityDate = value;
    present.add("maturityDate");
  }

  public LocalDate getMaturityDate() {
    return maturityDate;
  }

  private Integer paymentDayOfMonth;

  @JsonSetter("paymentDayOfMonth")
  public void setPaymentDayOfMonth(Integer value) {
    this.paymentDayOfMonth = value;
    present.add("paymentDayOfMonth");
  }

  public Integer getPaymentDayOfMonth() {
    return paymentDayOfMonth;
  }

  private String currency;

  @JsonSetter("currency")
  public void setCurrency(String value) {
    this.currency = value;
    present.add("currency");
  }

  public String getCurrency() {
    return currency;
  }

  public boolean has(String field) {
    return present.contains(field);
  }

  public void validate(boolean create) {
    if (create) {
      if (!present.contains("loanNumber"))
        throw new IllegalArgumentException("loanNumber is required");
      if (!present.contains("loanType")) throw new IllegalArgumentException("loanType is required");
      if (!present.contains("principalAmount"))
        throw new IllegalArgumentException("principalAmount is required");
      if (!present.contains("outstandingPrincipal"))
        throw new IllegalArgumentException("outstandingPrincipal is required");
      if (!present.contains("interestRate"))
        throw new IllegalArgumentException("interestRate is required");
      if (!present.contains("rateType")) throw new IllegalArgumentException("rateType is required");
      if (!present.contains("compounding"))
        throw new IllegalArgumentException("compounding is required");
      if (!present.contains("status")) throw new IllegalArgumentException("status is required");
      if (!present.contains("originationDate"))
        throw new IllegalArgumentException("originationDate is required");
      if (!present.contains("maturityDate"))
        throw new IllegalArgumentException("maturityDate is required");
      if (!present.contains("paymentDayOfMonth"))
        throw new IllegalArgumentException("paymentDayOfMonth is required");
      if (!present.contains("currency")) throw new IllegalArgumentException("currency is required");
    }
  }
}
