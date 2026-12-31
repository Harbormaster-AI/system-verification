package com.globalbank.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "hm_Bank")
public class Bank {
  @Id @JsonIgnore private String id;

  private String name;
  private String legalName;
  @Valid private BIC swiftBic;
  private String headquartersCountry;
  private String website;
  @JsonIgnore private List<String> BranchesIds = new ArrayList<>();

  public List<String> getBranchesIds() {
    return BranchesIds;
  }

  public void setBranchesIds(List<String> value) {
    this.BranchesIds = value;
  }

  @JsonIgnore private List<String> ProductsIds = new ArrayList<>();

  public List<String> getProductsIds() {
    return ProductsIds;
  }

  public void setProductsIds(List<String> value) {
    this.ProductsIds = value;
  }

  @JsonIgnore private List<String> CustomersIds = new ArrayList<>();

  public List<String> getCustomersIds() {
    return CustomersIds;
  }

  public void setCustomersIds(List<String> value) {
    this.CustomersIds = value;
  }

  @JsonIgnore private List<String> AccountsIds = new ArrayList<>();

  public List<String> getAccountsIds() {
    return AccountsIds;
  }

  public void setAccountsIds(List<String> value) {
    this.AccountsIds = value;
  }

  @JsonIgnore private List<String> PaymentCardsIds = new ArrayList<>();

  public List<String> getPaymentCardsIds() {
    return PaymentCardsIds;
  }

  public void setPaymentCardsIds(List<String> value) {
    this.PaymentCardsIds = value;
  }

  @JsonIgnore private List<String> LoanAccountsIds = new ArrayList<>();

  public List<String> getLoanAccountsIds() {
    return LoanAccountsIds;
  }

  public void setLoanAccountsIds(List<String> value) {
    this.LoanAccountsIds = value;
  }

  @JsonIgnore private List<String> ExchangeRatesIds = new ArrayList<>();

  public List<String> getExchangeRatesIds() {
    return ExchangeRatesIds;
  }

  public void setExchangeRatesIds(List<String> value) {
    this.ExchangeRatesIds = value;
  }

  @JsonIgnore private List<String> ConsentsIds = new ArrayList<>();

  public List<String> getConsentsIds() {
    return ConsentsIds;
  }

  public void setConsentsIds(List<String> value) {
    this.ConsentsIds = value;
  }

  @JsonIgnore private List<String> ThirdPartyProvidersIds = new ArrayList<>();

  public List<String> getThirdPartyProvidersIds() {
    return ThirdPartyProvidersIds;
  }

  public void setThirdPartyProvidersIds(List<String> value) {
    this.ThirdPartyProvidersIds = value;
  }

  public Bank() {}

  public String getId() {
    return id;
  }

  public void setId(String value) {
    this.id = value;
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
