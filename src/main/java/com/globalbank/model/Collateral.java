package com.globalbank.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "hm_Collateral")
public class Collateral {
  @Id @JsonIgnore private String id;

  private String collateralIdentifier;
  private CollateralType collateralType;
  @Valid private Money appraisedValue;
  private String description;
  @Valid private Address location;
  @JsonIgnore private String LoanAccountId;

  public String getLoanAccountId() {
    return LoanAccountId;
  }

  public void setLoanAccountId(String value) {
    this.LoanAccountId = value;
  }

  public Collateral() {}

  public String getId() {
    return id;
  }

  public void setId(String value) {
    this.id = value;
  }

  public String getCollateralIdentifier() {
    return collateralIdentifier;
  }

  public void setCollateralIdentifier(String value) {
    this.collateralIdentifier = value;
  }

  public CollateralType getCollateralType() {
    return collateralType;
  }

  public void setCollateralType(CollateralType value) {
    this.collateralType = value;
  }

  public Money getAppraisedValue() {
    return appraisedValue;
  }

  public void setAppraisedValue(Money value) {
    this.appraisedValue = value;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String value) {
    this.description = value;
  }

  public Address getLocation() {
    return location;
  }

  public void setLocation(Address value) {
    this.location = value;
  }
}
