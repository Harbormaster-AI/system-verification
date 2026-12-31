package com.globalbank.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "hm_FundsTransfer")
public class FundsTransfer {
  @Id @JsonIgnore private String id;

  private String transferReference;
  @Valid private Money amount;
  private LocalDate requestedDate;
  private LocalDate executionDate;
  private PaymentMethod method;
  private PaymentStatus status;
  private String purpose;
  @Valid private Money feeAmount;
  @JsonIgnore private String SourceAccountId;

  public String getSourceAccountId() {
    return SourceAccountId;
  }

  public void setSourceAccountId(String value) {
    this.SourceAccountId = value;
  }

  @JsonIgnore private String DestinationAccountId;

  public String getDestinationAccountId() {
    return DestinationAccountId;
  }

  public void setDestinationAccountId(String value) {
    this.DestinationAccountId = value;
  }

  @JsonIgnore private String ExternalBeneficiaryId;

  public String getExternalBeneficiaryId() {
    return ExternalBeneficiaryId;
  }

  public void setExternalBeneficiaryId(String value) {
    this.ExternalBeneficiaryId = value;
  }

  @JsonIgnore private String InitiatedById;

  public String getInitiatedById() {
    return InitiatedById;
  }

  public void setInitiatedById(String value) {
    this.InitiatedById = value;
  }

  @JsonIgnore private List<String> TransactionsIds = new ArrayList<>();

  public List<String> getTransactionsIds() {
    return TransactionsIds;
  }

  public void setTransactionsIds(List<String> value) {
    this.TransactionsIds = value;
  }

  public FundsTransfer() {}

  public String getId() {
    return id;
  }

  public void setId(String value) {
    this.id = value;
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
