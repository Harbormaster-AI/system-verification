package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;

@Entity
@Table(name = "hm_LoanPayment")
@Access(AccessType.FIELD)
public class LoanPayment {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JsonIgnore
  private Long id;

  @Column(name = "attr_paymentReference", nullable = true)
  private String paymentReference;

  @Valid
  @Embedded
  @AttributeOverrides({
    @AttributeOverride(
        name = "amount",
        column = @Column(name = "attr_amount_amount", nullable = true)),
    @AttributeOverride(
        name = "currency",
        column = @Column(name = "attr_amount_currency", nullable = true))
  })
  private Money amount;

  @Column(name = "attr_paymentDate", nullable = true)
  private LocalDate paymentDate;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_method", nullable = true)
  private PaymentMethod method;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_status", nullable = true)
  private PaymentStatus status;

  @JsonIgnore
  @ManyToOne(optional = false)
  @JoinColumn(name = "ref_LoanAccount")
  private LoanAccount LoanAccount;

  public LoanAccount getLoanAccount() {
    return LoanAccount;
  }

  public void setLoanAccount(LoanAccount value) {
    this.LoanAccount = value;
  }

  @JsonIgnore
  @ManyToOne(optional = false)
  @JoinColumn(name = "ref_Transaction")
  private Transaction Transaction;

  public Transaction getTransaction() {
    return Transaction;
  }

  public void setTransaction(Transaction value) {
    this.Transaction = value;
  }

  public LoanPayment() {}

  @JsonIgnore
  public Long getId() {
    return id;
  }

  public void setId(Long value) {
    this.id = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return id == null ? Map.of() : Map.of("self", "/api/domain/loanPayment/" + id);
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
