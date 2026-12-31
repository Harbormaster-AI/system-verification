package com.globalbank.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "hm_ExternalAccount")
public class ExternalAccount {
  @Id @JsonIgnore private String id;

  private String name;
  @Valid private IBAN iban;
  @Valid private AccountNumber accountNumber;
  @Valid private BIC bic;
  private String bankName;
  private String country;
  @JsonIgnore private String CustomerId;

  public String getCustomerId() {
    return CustomerId;
  }

  public void setCustomerId(String value) {
    this.CustomerId = value;
  }

  @JsonIgnore private List<String> TransactionsIds = new ArrayList<>();

  public List<String> getTransactionsIds() {
    return TransactionsIds;
  }

  public void setTransactionsIds(List<String> value) {
    this.TransactionsIds = value;
  }

  public ExternalAccount() {}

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

  public IBAN getIban() {
    return iban;
  }

  public void setIban(IBAN value) {
    this.iban = value;
  }

  public AccountNumber getAccountNumber() {
    return accountNumber;
  }

  public void setAccountNumber(AccountNumber value) {
    this.accountNumber = value;
  }

  public BIC getBic() {
    return bic;
  }

  public void setBic(BIC value) {
    this.bic = value;
  }

  public String getBankName() {
    return bankName;
  }

  public void setBankName(String value) {
    this.bankName = value;
  }

  public String getCountry() {
    return country;
  }

  public void setCountry(String value) {
    this.country = value;
  }
}
