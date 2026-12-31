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
@Table(name = "hm_Bank")
@Access(AccessType.FIELD)
public class Bank {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JsonIgnore
  private Long id;

  @Column(name = "attr_name", nullable = true)
  private String name;

  @Column(name = "attr_legalName", nullable = true)
  private String legalName;

  @Valid
  @Embedded
  @AttributeOverrides({
    @AttributeOverride(
        name = "value",
        column = @Column(name = "attr_swiftBic_value", nullable = true))
  })
  private BIC swiftBic;

  @Column(name = "attr_headquartersCountry", nullable = true)
  private String headquartersCountry;

  @Column(name = "attr_website", nullable = true)
  private String website;

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_Bank_Branches",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<Branch> Branches = new ArrayList<>();

  public List<Branch> getBranches() {
    return Branches;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_Bank_Products",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<BankingProduct> Products = new ArrayList<>();

  public List<BankingProduct> getProducts() {
    return Products;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_Bank_Customers",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<Customer> Customers = new ArrayList<>();

  public List<Customer> getCustomers() {
    return Customers;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_Bank_Accounts",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<Account> Accounts = new ArrayList<>();

  public List<Account> getAccounts() {
    return Accounts;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_Bank_PaymentCards",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<PaymentCard> PaymentCards = new ArrayList<>();

  public List<PaymentCard> getPaymentCards() {
    return PaymentCards;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_Bank_LoanAccounts",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<LoanAccount> LoanAccounts = new ArrayList<>();

  public List<LoanAccount> getLoanAccounts() {
    return LoanAccounts;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_Bank_ExchangeRates",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<ExchangeRate> ExchangeRates = new ArrayList<>();

  public List<ExchangeRate> getExchangeRates() {
    return ExchangeRates;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_Bank_Consents",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<Consent> Consents = new ArrayList<>();

  public List<Consent> getConsents() {
    return Consents;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_Bank_ThirdPartyProviders",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<ThirdPartyProvider> ThirdPartyProviders = new ArrayList<>();

  public List<ThirdPartyProvider> getThirdPartyProviders() {
    return ThirdPartyProviders;
  }

  public Bank() {}

  @JsonIgnore
  public Long getId() {
    return id;
  }

  public void setId(Long value) {
    this.id = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return id == null ? Map.of() : Map.of("self", "/api/domain/bank/" + id);
  }

  public String getName() {
    return name;
  }

  public void setName(String value) {
    this.name = value;
  }

  public String getLegalName() {
    return legalName;
  }

  public void setLegalName(String value) {
    this.legalName = value;
  }

  public BIC getSwiftBic() {
    return swiftBic;
  }

  public void setSwiftBic(BIC value) {
    this.swiftBic = value;
  }

  public String getHeadquartersCountry() {
    return headquartersCountry;
  }

  public void setHeadquartersCountry(String value) {
    this.headquartersCountry = value;
  }

  public String getWebsite() {
    return website;
  }

  public void setWebsite(String value) {
    this.website = value;
  }
}
