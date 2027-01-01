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
@Table(name = "hm_Branch")
@Access(AccessType.FIELD)
public class Branch {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JsonIgnore
  private Long id;

  @Column(name = "attr_name", nullable = true)
  private String name;

  @Column(name = "attr_branchCode", nullable = true)
  private String branchCode;

  @Valid
  @Embedded
  @AttributeOverrides({
    @AttributeOverride(
        name = "street",
        column = @Column(name = "attr_address_street", nullable = true)),
    @AttributeOverride(
        name = "city",
        column = @Column(name = "attr_address_city", nullable = true)),
    @AttributeOverride(
        name = "state",
        column = @Column(name = "attr_address_state", nullable = true)),
    @AttributeOverride(
        name = "postalCode",
        column = @Column(name = "attr_address_postalCode", nullable = true)),
    @AttributeOverride(
        name = "country",
        column = @Column(name = "attr_address_country", nullable = true))
  })
  private Address address;

  @Column(name = "attr_phone", nullable = true)
  private String phone;

  @Column(name = "attr_openingHours", nullable = true)
  private String openingHours;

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
  @OneToMany
  @JoinTable(
      name = "rel_Branch_Accounts",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<Account> Accounts = new ArrayList<>();

  public List<Account> getAccounts() {
    return Accounts;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_Branch_LoanAccounts",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<LoanAccount> LoanAccounts = new ArrayList<>();

  public List<LoanAccount> getLoanAccounts() {
    return LoanAccounts;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_Branch_Atms",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<ATM> Atms = new ArrayList<>();

  public List<ATM> getAtms() {
    return Atms;
  }

  public Branch() {}

  @JsonIgnore
  public Long getId() {
    return id;
  }

  public void setId(Long value) {
    this.id = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return id == null ? Map.of() : Map.of("self", "/api/domain/branch/" + id);
  }

  public String getName() {
    return name;
  }

  public void setName(String value) {
    this.name = value;
  }

  public String getBranchCode() {
    return branchCode;
  }

  public void setBranchCode(String value) {
    this.branchCode = value;
  }

  public Address getAddress() {
    return address;
  }

  public void setAddress(Address value) {
    this.address = value;
  }

  public String getPhone() {
    return phone;
  }

  public void setPhone(String value) {
    this.phone = value;
  }

  public String getOpeningHours() {
    return openingHours;
  }

  public void setOpeningHours(String value) {
    this.openingHours = value;
  }
}
