package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;

@Entity
@Table(name = "hm_Dispute")
@Access(AccessType.FIELD)
public class Dispute {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JsonIgnore
  private Long id;

  @Column(name = "attr_disputeReference", nullable = true)
  private String disputeReference;

  @Column(name = "attr_raisedOn", nullable = true)
  private LocalDate raisedOn;

  @Column(name = "attr_reason", nullable = true)
  private String reason;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_status", nullable = true)
  private DisputeStatus status;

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

  @JsonIgnore
  @ManyToOne(optional = false)
  @JoinColumn(name = "ref_Customer")
  private Customer Customer;

  public Customer getCustomer() {
    return Customer;
  }

  public void setCustomer(Customer value) {
    this.Customer = value;
  }

  @JsonIgnore
  @ManyToOne(optional = false)
  @JoinColumn(name = "ref_Account")
  private Account Account;

  public Account getAccount() {
    return Account;
  }

  public void setAccount(Account value) {
    this.Account = value;
  }

  @JsonIgnore
  @ManyToOne(optional = false)
  @JoinColumn(name = "ref_PaymentCard")
  private PaymentCard PaymentCard;

  public PaymentCard getPaymentCard() {
    return PaymentCard;
  }

  public void setPaymentCard(PaymentCard value) {
    this.PaymentCard = value;
  }

  public Dispute() {}

  @JsonIgnore
  public Long getId() {
    return id;
  }

  public void setId(Long value) {
    this.id = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return id == null ? Map.of() : Map.of("self", "/api/domain/dispute/" + id);
  }

  public String getDisputeReference() {
    return disputeReference;
  }

  public void setDisputeReference(String value) {
    this.disputeReference = value;
  }

  public LocalDate getRaisedOn() {
    return raisedOn;
  }

  public void setRaisedOn(LocalDate value) {
    this.raisedOn = value;
  }

  public String getReason() {
    return reason;
  }

  public void setReason(String value) {
    this.reason = value;
  }

  public DisputeStatus getStatus() {
    return status;
  }

  public void setStatus(DisputeStatus value) {
    this.status = value;
  }
}
