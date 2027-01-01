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
@Table(name = "hm_Customer")
@Access(AccessType.FIELD)
public class Customer {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JsonIgnore
  private Long id;

  @Column(name = "attr_firstName", nullable = true)
  private String firstName;

  @Column(name = "attr_lastName", nullable = true)
  private String lastName;

  @Column(name = "attr_legalName", nullable = true)
  private String legalName;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_customerType", nullable = true)
  private CustomerType customerType;

  @Column(name = "attr_dateOfBirth", nullable = true)
  private LocalDate dateOfBirth;

  @Column(name = "attr_taxId", nullable = true)
  private String taxId;

  @Column(name = "attr_email", nullable = true)
  private String email;

  @Column(name = "attr_phone", nullable = true)
  private String phone;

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

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_riskRating", nullable = true)
  private RiskRating riskRating;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_kycStatus", nullable = true)
  private KycStatus kycStatus;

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
      name = "rel_Customer_Accounts",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<Account> Accounts = new ArrayList<>();

  public List<Account> getAccounts() {
    return Accounts;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_Customer_LoanAccounts",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<LoanAccount> LoanAccounts = new ArrayList<>();

  public List<LoanAccount> getLoanAccounts() {
    return LoanAccounts;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_Customer_PaymentCards",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<PaymentCard> PaymentCards = new ArrayList<>();

  public List<PaymentCard> getPaymentCards() {
    return PaymentCards;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_Customer_ExternalAccounts",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<ExternalAccount> ExternalAccounts = new ArrayList<>();

  public List<ExternalAccount> getExternalAccounts() {
    return ExternalAccounts;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_Customer_FundsTransfers",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<FundsTransfer> FundsTransfers = new ArrayList<>();

  public List<FundsTransfer> getFundsTransfers() {
    return FundsTransfers;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_Customer_Disputes",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<Dispute> Disputes = new ArrayList<>();

  public List<Dispute> getDisputes() {
    return Disputes;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_Customer_KycProfiles",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<KycProfile> KycProfiles = new ArrayList<>();

  public List<KycProfile> getKycProfiles() {
    return KycProfiles;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_Customer_Consents",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<Consent> Consents = new ArrayList<>();

  public List<Consent> getConsents() {
    return Consents;
  }

  public Customer() {}

  @JsonIgnore
  public Long getId() {
    return id;
  }

  public void setId(Long value) {
    this.id = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return id == null ? Map.of() : Map.of("self", "/api/domain/customer/" + id);
  }

  public String getFirstName() {
    return firstName;
  }

  public void setFirstName(String value) {
    this.firstName = value;
  }

  public String getLastName() {
    return lastName;
  }

  public void setLastName(String value) {
    this.lastName = value;
  }

  public String getLegalName() {
    return legalName;
  }

  public void setLegalName(String value) {
    this.legalName = value;
  }

  public CustomerType getCustomerType() {
    return customerType;
  }

  public void setCustomerType(CustomerType value) {
    this.customerType = value;
  }

  public LocalDate getDateOfBirth() {
    return dateOfBirth;
  }

  public void setDateOfBirth(LocalDate value) {
    this.dateOfBirth = value;
  }

  public String getTaxId() {
    return taxId;
  }

  public void setTaxId(String value) {
    this.taxId = value;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String value) {
    this.email = value;
  }

  public String getPhone() {
    return phone;
  }

  public void setPhone(String value) {
    this.phone = value;
  }

  public Address getAddress() {
    return address;
  }

  public void setAddress(Address value) {
    this.address = value;
  }

  public RiskRating getRiskRating() {
    return riskRating;
  }

  public void setRiskRating(RiskRating value) {
    this.riskRating = value;
  }

  public KycStatus getKycStatus() {
    return kycStatus;
  }

  public void setKycStatus(KycStatus value) {
    this.kycStatus = value;
  }
}
