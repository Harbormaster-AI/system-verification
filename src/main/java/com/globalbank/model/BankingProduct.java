package com.globalbank.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "hm_BankingProduct")
public class BankingProduct {
  @Id @JsonIgnore private String id;

  private String productCode;
  private String name;
  private ProductCategory productCategory;
  private String description;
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

  public BankingProduct() {}

  public String getId() {
    return id;
  }

  public void setId(String value) {
    this.id = value;
  }

  public String getProductCode() {
    return productCode;
  }

  public void setProductCode(String value) {
    this.productCode = value;
  }

  public String getName() {
    return name;
  }

  public void setName(String value) {
    this.name = value;
  }

  public ProductCategory getProductCategory() {
    return productCategory;
  }

  public void setProductCategory(ProductCategory value) {
    this.productCategory = value;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String value) {
    this.description = value;
  }
}
