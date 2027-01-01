package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.UUID;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

@Node("Account")
public class Account {
  @Id
  @Property("graphId")
  @JsonIgnore
  private String graphId = UUID.randomUUID().toString();

  @org.springframework.data.neo4j.core.schema.CompositeProperty(
      converter = AccountNumberConverter.class)
  private AccountNumber accountNumber;

  @org.springframework.data.neo4j.core.schema.CompositeProperty(converter = IBANConverter.class)
  private IBAN iban;

  @org.springframework.data.neo4j.core.schema.Property("accountName")
  private String accountName;

  @org.springframework.data.neo4j.core.schema.Property("accountType")
  private String accountType;

  @org.springframework.data.neo4j.core.schema.Property("ownershipType")
  private String ownershipType;

  @org.springframework.data.neo4j.core.schema.Property("currency")
  private String currency;

  @org.springframework.data.neo4j.core.schema.Property("status")
  private String status;

  @org.springframework.data.neo4j.core.schema.Property("openedOn")
  private java.time.LocalDate openedOn;

  @org.springframework.data.neo4j.core.schema.Property("closedOn")
  private java.time.LocalDate closedOn;

  public Account() {}

  public String getGraphId() {
    return graphId;
  }

  public void setGraphId(String value) {
    graphId = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return graphId == null ? Map.of() : Map.of("self", "/graph/Account/" + graphId);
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

  public String getAccountType() {
    return accountType;
  }

  public void setAccountType(String value) {
    this.accountType = value;
  }

  public String getOwnershipType() {
    return ownershipType;
  }

  public void setOwnershipType(String value) {
    this.ownershipType = value;
  }

  public String getCurrency() {
    return currency;
  }

  public void setCurrency(String value) {
    this.currency = value;
  }

  public String getStatus() {
    return status;
  }

  public void setStatus(String value) {
    this.status = value;
  }

  public java.time.LocalDate getOpenedOn() {
    return openedOn;
  }

  public void setOpenedOn(java.time.LocalDate value) {
    this.openedOn = value;
  }

  public java.time.LocalDate getClosedOn() {
    return closedOn;
  }

  public void setClosedOn(java.time.LocalDate value) {
    this.closedOn = value;
  }
}
