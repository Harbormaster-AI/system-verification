package com.globalbank.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "hm_Account")
public class Account {
  @Id @JsonIgnore private String id;

  @Valid private AccountNumber accountNumber;
  @Valid private IBAN iban;
  private String accountName;
  private AccountType accountType;
  private AccountOwnershipType ownershipType;
  private String currency;
  private AccountStatus status;
  private LocalDate openedOn;
  private LocalDate closedOn;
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

  @JsonIgnore private List<String> OwnersIds = new ArrayList<>();

  public List<String> getOwnersIds() {
    return OwnersIds;
  }

  public void setOwnersIds(List<String> value) {
    this.OwnersIds = value;
  }

  @JsonIgnore private List<String> TransactionsIds = new ArrayList<>();

  public List<String> getTransactionsIds() {
    return TransactionsIds;
  }

  public void setTransactionsIds(List<String> value) {
    this.TransactionsIds = value;
  }

  @JsonIgnore private List<String> StatementsIds = new ArrayList<>();

  public List<String> getStatementsIds() {
    return StatementsIds;
  }

  public void setStatementsIds(List<String> value) {
    this.StatementsIds = value;
  }

  @JsonIgnore private List<String> StandingInstructionsIds = new ArrayList<>();

  public List<String> getStandingInstructionsIds() {
    return StandingInstructionsIds;
  }

  public void setStandingInstructionsIds(List<String> value) {
    this.StandingInstructionsIds = value;
  }

  @JsonIgnore private List<String> FeeChargesIds = new ArrayList<>();

  public List<String> getFeeChargesIds() {
    return FeeChargesIds;
  }

  public void setFeeChargesIds(List<String> value) {
    this.FeeChargesIds = value;
  }

  public Account() {}

  public String getId() {
    return id;
  }

  public void setId(String value) {
    this.id = value;
  }

  public AccountNumber getAccountNumber() {
    return accountNumber;
  }

  public void setAccountNumber(AccountNumber value) {
    this.accountNumber = value;
  }

  public IBAN getIban() {
    return iban;
  }

  public void setIban(IBAN value) {
    this.iban = value;
  }

  public String getAccountName() {
    return accountName;
  }

  public void setAccountName(String value) {
    this.accountName = value;
  }

  public AccountType getAccountType() {
    return accountType;
  }

  public void setAccountType(AccountType value) {
    this.accountType = value;
  }

  public AccountOwnershipType getOwnershipType() {
    return ownershipType;
  }

  public void setOwnershipType(AccountOwnershipType value) {
    this.ownershipType = value;
  }

  public String getCurrency() {
    return currency;
  }

  public void setCurrency(String value) {
    this.currency = value;
  }

  public AccountStatus getStatus() {
    return status;
  }

  public void setStatus(AccountStatus value) {
    this.status = value;
  }

  public LocalDate getOpenedOn() {
    return openedOn;
  }

  public void setOpenedOn(LocalDate value) {
    this.openedOn = value;
  }

  public LocalDate getClosedOn() {
    return closedOn;
  }

  public void setClosedOn(LocalDate value) {
    this.closedOn = value;
  }
}
