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
@Table(name = "hm_FundsTransfer")
@Access(AccessType.FIELD)
public class FundsTransfer {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JsonIgnore
  private Long id;

  @Column(name = "attr_transferReference", nullable = true)
  private String transferReference;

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

  @Column(name = "attr_requestedDate", nullable = true)
  private LocalDate requestedDate;

  @Column(name = "attr_executionDate", nullable = true)
  private LocalDate executionDate;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_method", nullable = true)
  private PaymentMethod method;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_status", nullable = true)
  private PaymentStatus status;

  @Column(name = "attr_purpose", nullable = true)
  private String purpose;

  @Valid
  @Embedded
  @AttributeOverrides({
    @AttributeOverride(
        name = "amount",
        column = @Column(name = "attr_feeAmount_amount", nullable = true)),
    @AttributeOverride(
        name = "currency",
        column = @Column(name = "attr_feeAmount_currency", nullable = true))
  })
  private Money feeAmount;

  @JsonIgnore
  @ManyToOne(optional = false)
  @JoinColumn(name = "ref_SourceAccount")
  private Account SourceAccount;

  public Account getSourceAccount() {
    return SourceAccount;
  }

  public void setSourceAccount(Account value) {
    this.SourceAccount = value;
  }

  @JsonIgnore
  @ManyToOne(optional = false)
  @JoinColumn(name = "ref_DestinationAccount")
  private Account DestinationAccount;

  public Account getDestinationAccount() {
    return DestinationAccount;
  }

  public void setDestinationAccount(Account value) {
    this.DestinationAccount = value;
  }

  @JsonIgnore
  @ManyToOne(optional = false)
  @JoinColumn(name = "ref_ExternalBeneficiary")
  private ExternalAccount ExternalBeneficiary;

  public ExternalAccount getExternalBeneficiary() {
    return ExternalBeneficiary;
  }

  public void setExternalBeneficiary(ExternalAccount value) {
    this.ExternalBeneficiary = value;
  }

  @JsonIgnore
  @ManyToOne(optional = false)
  @JoinColumn(name = "ref_InitiatedBy")
  private Customer InitiatedBy;

  public Customer getInitiatedBy() {
    return InitiatedBy;
  }

  public void setInitiatedBy(Customer value) {
    this.InitiatedBy = value;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_FundsTransfer_Transactions",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<Transaction> Transactions = new ArrayList<>();

  public List<Transaction> getTransactions() {
    return Transactions;
  }

  public FundsTransfer() {}

  @JsonIgnore
  public Long getId() {
    return id;
  }

  public void setId(Long value) {
    this.id = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return id == null ? Map.of() : Map.of("self", "/api/domain/fundsTransfer/" + id);
  }

  public String getTransferReference() {
    return transferReference;
  }

  public void setTransferReference(String value) {
    this.transferReference = value;
  }

  public Money getAmount() {
    return amount;
  }

  public void setAmount(Money value) {
    this.amount = value;
  }

  public LocalDate getRequestedDate() {
    return requestedDate;
  }

  public void setRequestedDate(LocalDate value) {
    this.requestedDate = value;
  }

  public LocalDate getExecutionDate() {
    return executionDate;
  }

  public void setExecutionDate(LocalDate value) {
    this.executionDate = value;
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

  public String getPurpose() {
    return purpose;
  }

  public void setPurpose(String value) {
    this.purpose = value;
  }

  public Money getFeeAmount() {
    return feeAmount;
  }

  public void setFeeAmount(Money value) {
    this.feeAmount = value;
  }
}
