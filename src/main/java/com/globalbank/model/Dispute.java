package com.globalbank.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "hm_Dispute")
public class Dispute {
  @Id @JsonIgnore private String id;

  private String disputeReference;
  private LocalDate raisedOn;
  private String reason;
  private DisputeStatus status;
  @JsonIgnore private String TransactionId;

  public String getTransactionId() {
    return TransactionId;
  }

  public void setTransactionId(String value) {
    this.TransactionId = value;
  }

  @JsonIgnore private String CustomerId;

  public String getCustomerId() {
    return CustomerId;
  }

  public void setCustomerId(String value) {
    this.CustomerId = value;
  }

  @JsonIgnore private String AccountId;

  public String getAccountId() {
    return AccountId;
  }

  public void setAccountId(String value) {
    this.AccountId = value;
  }

  @JsonIgnore private String PaymentCardId;

  public String getPaymentCardId() {
    return PaymentCardId;
  }

  public void setPaymentCardId(String value) {
    this.PaymentCardId = value;
  }

  public Dispute() {}

  public String getId() {
    return id;
  }

  public void setId(String value) {
    this.id = value;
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
