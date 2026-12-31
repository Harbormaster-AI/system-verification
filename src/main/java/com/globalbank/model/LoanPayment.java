package com.globalbank.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "hm_LoanPayment")
public class LoanPayment {
  @Id @JsonIgnore private String id;

  private String paymentReference;
  @Valid private Money amount;
  private LocalDate paymentDate;
  private PaymentMethod method;
  private PaymentStatus status;
  @JsonIgnore private String LoanAccountId;

  public String getLoanAccountId() {
    return LoanAccountId;
  }

  public void setLoanAccountId(String value) {
    this.LoanAccountId = value;
  }

  @JsonIgnore private String TransactionId;

  public String getTransactionId() {
    return TransactionId;
  }

  public void setTransactionId(String value) {
    this.TransactionId = value;
  }

  public LoanPayment() {}

  public String getId() {
    return id;
  }

  public void setId(String value) {
    this.id = value;
  }

  public String getPaymentReference() {
    return paymentReference;
  }

  public void setPaymentReference(String value) {
    this.paymentReference = value;
  }

  public Money getAmount() {
    return amount;
  }

  public void setAmount(Money value) {
    this.amount = value;
  }

  public LocalDate getPaymentDate() {
    return paymentDate;
  }

  public void setPaymentDate(LocalDate value) {
    this.paymentDate = value;
  }

  public PaymentMethod getMethod() {
    return method;
  }

  public void setMethod(PaymentMethod value) {
    this.method = value;
  }

  public PaymentStatus getStatus() {
    return status;
  }

  public void setStatus(PaymentStatus value) {
    this.status = value;
  }
}
