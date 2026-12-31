package com.globalbank.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "hm_LoanAccount")
public class LoanAccount {
  @Id @JsonIgnore private String id;

  private String loanNumber;
  private LoanType loanType;
  @Valid private Money principalAmount;
  @Valid private Money outstandingPrincipal;
  @Valid private Percentage interestRate;
  private RateType rateType;
  private InterestCompounding compounding;
  private LoanStatus status;
  private LocalDate originationDate;
  private LocalDate maturityDate;
  private Integer paymentDayOfMonth;
  private String currency;
  @JsonIgnore private String BankId;

  public String getBankId() {
    return BankId;
  }

  public void setBankId(String value) {
    this.BankId = value;
  }

  @JsonIgnore private String BranchId;

  public String getBranchId() {
    return BranchId;
  }

  public void setBranchId(String value) {
    this.BranchId = value;
  }

  @JsonIgnore private String ProductId;

  public String getProductId() {
    return ProductId;
  }

  public void setProductId(String value) {
    this.ProductId = value;
  }

  @JsonIgnore private List<String> BorrowersIds = new ArrayList<>();

  public List<String> getBorrowersIds() {
    return BorrowersIds;
  }

  public void setBorrowersIds(List<String> value) {
    this.BorrowersIds = value;
  }

  @JsonIgnore private List<String> RepaymentScheduleIds = new ArrayList<>();

  public List<String> getRepaymentScheduleIds() {
    return RepaymentScheduleIds;
  }

  public void setRepaymentScheduleIds(List<String> value) {
    this.RepaymentScheduleIds = value;
  }

  @JsonIgnore private List<String> PaymentsIds = new ArrayList<>();

  public List<String> getPaymentsIds() {
    return PaymentsIds;
  }

  public void setPaymentsIds(List<String> value) {
    this.PaymentsIds = value;
  }

  @JsonIgnore private List<String> CollateralIds = new ArrayList<>();

  public List<String> getCollateralIds() {
    return CollateralIds;
  }

  public void setCollateralIds(List<String> value) {
    this.CollateralIds = value;
  }

  @JsonIgnore private List<String> FeeChargesIds = new ArrayList<>();

  public List<String> getFeeChargesIds() {
    return FeeChargesIds;
  }

  public void setFeeChargesIds(List<String> value) {
    this.FeeChargesIds = value;
  }

  public LoanAccount() {}

  public String getId() {
    return id;
  }

  public void setId(String value) {
    this.id = value;
  }

  public String getLoanNumber() {
    return loanNumber;
  }

  public void setLoanNumber(String value) {
    this.loanNumber = value;
  }

  public LoanType getLoanType() {
    return loanType;
  }

  public void setLoanType(LoanType value) {
    this.loanType = value;
  }

  public Money getPrincipalAmount() {
    return principalAmount;
  }

  public void setPrincipalAmount(Money value) {
    this.principalAmount = value;
  }

  public Money getOutstandingPrincipal() {
    return outstandingPrincipal;
  }

  public void setOutstandingPrincipal(Money value) {
    this.outstandingPrincipal = value;
  }

  public Percentage getInterestRate() {
    return interestRate;
  }

  public void setInterestRate(Percentage value) {
    this.interestRate = value;
  }

  public RateType getRateType() {
    return rateType;
  }

  public void setRateType(RateType value) {
    this.rateType = value;
  }

  public InterestCompounding getCompounding() {
    return compounding;
  }

  public void setCompounding(InterestCompounding value) {
    this.compounding = value;
  }

  public LoanStatus getStatus() {
    return status;
  }

  public void setStatus(LoanStatus value) {
    this.status = value;
  }

  public LocalDate getOriginationDate() {
    return originationDate;
  }

  public void setOriginationDate(LocalDate value) {
    this.originationDate = value;
  }

  public LocalDate getMaturityDate() {
    return maturityDate;
  }

  public void setMaturityDate(LocalDate value) {
    this.maturityDate = value;
  }

  public Integer getPaymentDayOfMonth() {
    return paymentDayOfMonth;
  }

  public void setPaymentDayOfMonth(Integer value) {
    this.paymentDayOfMonth = value;
  }

  public String getCurrency() {
    return currency;
  }

  public void setCurrency(String value) {
    this.currency = value;
  }
}
