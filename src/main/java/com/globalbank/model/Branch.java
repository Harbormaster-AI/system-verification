package com.globalbank.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "hm_Branch")
public class Branch {
  @Id @JsonIgnore private String id;

  private String name;
  private String branchCode;
  @Valid private Address address;
  private String phone;
  private String openingHours;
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

  @JsonIgnore private List<String> AtmsIds = new ArrayList<>();

  public List<String> getAtmsIds() {
    return AtmsIds;
  }

  public void setAtmsIds(List<String> value) {
    this.AtmsIds = value;
  }

  public Branch() {}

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
