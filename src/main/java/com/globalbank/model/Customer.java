package com.globalbank.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "hm_Customer")
public class Customer {
  @Id @JsonIgnore private String id;

  private String firstName;
  private String lastName;
  private String legalName;
  private CustomerType customerType;
  private LocalDate dateOfBirth;
  private String taxId;
  private String email;
  private String phone;
  @Valid private Address address;
  private RiskRating riskRating;
  private KycStatus kycStatus;
  @JsonIgnore private String BankId;

  public String getBankId() {
    return BankId;
  }

  public void setBankId(String value) {
    this.BankId = value;
  }

  @JsonIgnore private List<String> AccountsIds = new ArrayList<>();

  public List<String> getAccountsIds() {
    return AccountsIds;
  }

  public void setAccountsIds(List<String> value) {
    this.AccountsIds = value;
  }

  @JsonIgnore private List<String> LoanAccountsIds = new ArrayList<>();

  public List<String> getLoanAccountsIds() {
    return LoanAccountsIds;
  }

  public void setLoanAccountsIds(List<String> value) {
    this.LoanAccountsIds = value;
  }

  @JsonIgnore private List<String> PaymentCardsIds = new ArrayList<>();

  public List<String> getPaymentCardsIds() {
    return PaymentCardsIds;
  }

  public void setPaymentCardsIds(List<String> value) {
    this.PaymentCardsIds = value;
  }

  @JsonIgnore private List<String> ExternalAccountsIds = new ArrayList<>();

  public List<String> getExternalAccountsIds() {
    return ExternalAccountsIds;
  }

  public void setExternalAccountsIds(List<String> value) {
    this.ExternalAccountsIds = value;
  }

  @JsonIgnore private List<String> FundsTransfersIds = new ArrayList<>();

  public List<String> getFundsTransfersIds() {
    return FundsTransfersIds;
  }

  public void setFundsTransfersIds(List<String> value) {
    this.FundsTransfersIds = value;
  }

  @JsonIgnore private List<String> DisputesIds = new ArrayList<>();

  public List<String> getDisputesIds() {
    return DisputesIds;
  }

  public void setDisputesIds(List<String> value) {
    this.DisputesIds = value;
  }

  @JsonIgnore private List<String> KycProfilesIds = new ArrayList<>();

  public List<String> getKycProfilesIds() {
    return KycProfilesIds;
  }

  public void setKycProfilesIds(List<String> value) {
    this.KycProfilesIds = value;
  }

  @JsonIgnore private List<String> ConsentsIds = new ArrayList<>();

  public List<String> getConsentsIds() {
    return ConsentsIds;
  }

  public void setConsentsIds(List<String> value) {
    this.ConsentsIds = value;
  }

  public Customer() {}

  public String getId() {
    return id;
  }

  public void setId(String value) {
    this.id = value;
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
