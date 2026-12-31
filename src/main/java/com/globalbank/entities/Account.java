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
@Table(name = "hm_Account")
@Access(AccessType.FIELD)
public class Account {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JsonIgnore
  private Long id;

  @Valid
  @Embedded
  @AttributeOverrides({
    @AttributeOverride(
        name = "value",
        column = @Column(name = "attr_accountNumber_value", nullable = true))
  })
  private AccountNumber accountNumber;

  @Valid
  @Embedded
  @AttributeOverrides({
    @AttributeOverride(name = "value", column = @Column(name = "attr_iban_value", nullable = true))
  })
  private IBAN iban;

  @Column(name = "attr_accountName", nullable = true)
  private String accountName;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_accountType", nullable = true)
  private AccountType accountType;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_ownershipType", nullable = true)
  private AccountOwnershipType ownershipType;

  @Column(name = "attr_currency", nullable = true)
  private String currency;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_status", nullable = true)
  private AccountStatus status;

  @Column(name = "attr_openedOn", nullable = true)
  private LocalDate openedOn;

  @Column(name = "attr_closedOn", nullable = true)
  private LocalDate closedOn;

  @JsonIgnore
  @ManyToOne(optional = false)
  @JoinColumn(name = "ref_Bank")
  private Bank Bank;

  public Bank getBank() {
    return Bank;
  }

  public void setBank(Bank value) {
    this.Bank = value;
  }

  @JsonIgnore
  @ManyToOne(optional = false)
  @JoinColumn(name = "ref_Branch")
  private Branch Branch;

  public Branch getBranch() {
    return Branch;
  }

  public void setBranch(Branch value) {
    this.Branch = value;
  }

  @JsonIgnore
  @ManyToOne(optional = false)
  @JoinColumn(name = "ref_Product")
  private BankingProduct Product;

  public BankingProduct getProduct() {
    return Product;
  }

  public void setProduct(BankingProduct value) {
    this.Product = value;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_Account_Owners",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<Customer> Owners = new ArrayList<>();

  public List<Customer> getOwners() {
    return Owners;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_Account_Transactions",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<Transaction> Transactions = new ArrayList<>();

  public List<Transaction> getTransactions() {
    return Transactions;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_Account_Statements",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<AccountStatement> Statements = new ArrayList<>();

  public List<AccountStatement> getStatements() {
    return Statements;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_Account_StandingInstructions",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<StandingInstruction> StandingInstructions = new ArrayList<>();

  public List<StandingInstruction> getStandingInstructions() {
    return StandingInstructions;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_Account_FeeCharges",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<FeeCharge> FeeCharges = new ArrayList<>();

  public List<FeeCharge> getFeeCharges() {
    return FeeCharges;
  }

  public Account() {}

  @JsonIgnore
  public Long getId() {
    return id;
  }

  public void setId(Long value) {
    this.id = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return id == null ? Map.of() : Map.of("self", "/api/domain/account/" + id);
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
