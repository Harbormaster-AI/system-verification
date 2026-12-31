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
public class ExternalAccountRequest {
  private final Set<String> present = new HashSet<>();

  private String name;

  @JsonSetter("name")
  public void setName(String value) {
    this.name = value;
    present.add("name");
  }

  public String getName() {
    return name;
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

  @Valid private AccountNumber accountNumber;

  @JsonSetter("accountNumber")
  public void setAccountNumber(AccountNumber value) {
    this.accountNumber = value;
    present.add("accountNumber");
  }

  public AccountNumber getAccountNumber() {
    return accountNumber;
  }

  @Valid private BIC bic;

  @JsonSetter("bic")
  public void setBic(BIC value) {
    this.bic = value;
    present.add("bic");
  }

  public BIC getBic() {
    return bic;
  }

  private String bankName;

  @JsonSetter("bankName")
  public void setBankName(String value) {
    this.bankName = value;
    present.add("bankName");
  }

  public String getBankName() {
    return bankName;
  }

  private String country;

  @JsonSetter("country")
  public void setCountry(String value) {
    this.country = value;
    present.add("country");
  }

  public String getCountry() {
    return country;
  }

  public boolean has(String field) {
    return present.contains(field);
  }

  public void validate(boolean create) {
    if (create) {
      if (!present.contains("name")) throw new IllegalArgumentException("name is required");
      if (!present.contains("iban")) throw new IllegalArgumentException("iban is required");
      if (!present.contains("accountNumber"))
        throw new IllegalArgumentException("accountNumber is required");
      if (!present.contains("bic")) throw new IllegalArgumentException("bic is required");
      if (!present.contains("bankName")) throw new IllegalArgumentException("bankName is required");
      if (!present.contains("country")) throw new IllegalArgumentException("country is required");
    }
  }
}
