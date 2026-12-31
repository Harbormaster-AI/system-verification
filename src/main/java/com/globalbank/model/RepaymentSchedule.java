package com.globalbank.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "hm_RepaymentSchedule")
public class RepaymentSchedule {
  @Id @JsonIgnore private String id;

  private Integer installmentNumber;
  private LocalDate dueDate;
  @Valid private Money principalDue;
  @Valid private Money interestDue;
  @Valid private Money totalDue;
  private InstallmentStatus status;
  @JsonIgnore private String LoanAccountId;

  public String getLoanAccountId() {
    return LoanAccountId;
  }

  public void setLoanAccountId(String value) {
    this.LoanAccountId = value;
  }

  @JsonIgnore private String PaymentId;

  public String getPaymentId() {
    return PaymentId;
  }

  public void setPaymentId(String value) {
    this.PaymentId = value;
  }

  public RepaymentSchedule() {}

  public String getId() {
    return id;
  }

  public void setId(String value) {
    this.id = value;
  }

  public Integer getInstallmentNumber() {
    return installmentNumber;
  }

  public void setInstallmentNumber(Integer value) {
    this.installmentNumber = value;
  }

  public LocalDate getDueDate() {
    return dueDate;
  }

  public void setDueDate(LocalDate value) {
    this.dueDate = value;
  }

  public Money getPrincipalDue() {
    return principalDue;
  }

  public void setPrincipalDue(Money value) {
    this.principalDue = value;
  }

  public Money getInterestDue() {
    return interestDue;
  }

  public void setInterestDue(Money value) {
    this.interestDue = value;
  }

  public Money getTotalDue() {
    return totalDue;
  }

  public void setTotalDue(Money value) {
    this.totalDue = value;
  }

  public InstallmentStatus getStatus() {
    return status;
  }

  public void setStatus(InstallmentStatus value) {
    this.status = value;
  }
}
