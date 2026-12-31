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
public class AccountRequest {
  private final Set<String> present = new HashSet<>();

  @Valid private AccountNumber accountNumber;

  @JsonSetter("accountNumber")
  public void setAccountNumber(AccountNumber value) {
    this.accountNumber = value;
    present.add("accountNumber");
  }

  public AccountNumber getAccountNumber() {
    return accountNumber;
  }

  @Valid private IBAN iban;

  @JsonSetter("iban")
  public void setIban(IBAN value) {
    this.iban = value;
    present.add("iban");
  }

  public IBAN getIban() {
    return iban;
  }

  private String accountName;

  @JsonSetter("accountName")
  public void setAccountName(String value) {
    this.accountName = value;
    present.add("accountName");
  }

  public String getAccountName() {
    return accountName;
  }

  private AccountType accountType;

  @JsonSetter("accountType")
  public void setAccountType(AccountType value) {
    this.accountType = value;
    present.add("accountType");
  }

  public AccountType getAccountType() {
    return accountType;
  }

  private AccountOwnershipType ownershipType;

  @JsonSetter("ownershipType")
  public void setOwnershipType(AccountOwnershipType value) {
    this.ownershipType = value;
    present.add("ownershipType");
  }

  public AccountOwnershipType getOwnershipType() {
    return ownershipType;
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

  private AccountStatus status;

  @JsonSetter("status")
  public void setStatus(AccountStatus value) {
    this.status = value;
    present.add("status");
  }

  public AccountStatus getStatus() {
    return status;
  }

  private LocalDate openedOn;

  @JsonSetter("openedOn")
  public void setOpenedOn(LocalDate value) {
    this.openedOn = value;
    present.add("openedOn");
  }

  public LocalDate getOpenedOn() {
    return openedOn;
  }

  private LocalDate closedOn;

  @JsonSetter("closedOn")
  public void setClosedOn(LocalDate value) {
    this.closedOn = value;
    present.add("closedOn");
  }

  public LocalDate getClosedOn() {
    return closedOn;
  }

  public boolean has(String field) {
    return present.contains(field);
  }

  public void validate(boolean create) {
    if (create) {
      if (!present.contains("accountNumber"))
        throw new IllegalArgumentException("accountNumber is required");
      if (!present.contains("iban")) throw new IllegalArgumentException("iban is required");
      if (!present.contains("accountName"))
        throw new IllegalArgumentException("accountName is required");
      if (!present.contains("accountType"))
        throw new IllegalArgumentException("accountType is required");
      if (!present.contains("ownershipType"))
        throw new IllegalArgumentException("ownershipType is required");
      if (!present.contains("currency")) throw new IllegalArgumentException("currency is required");
      if (!present.contains("status")) throw new IllegalArgumentException("status is required");
      if (!present.contains("openedOn")) throw new IllegalArgumentException("openedOn is required");
      if (!present.contains("closedOn")) throw new IllegalArgumentException("closedOn is required");
    }
  }
}
