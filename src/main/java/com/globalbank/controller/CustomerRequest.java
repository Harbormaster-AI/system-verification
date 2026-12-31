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
public class CustomerRequest {
  private final Set<String> present = new HashSet<>();

  private String firstName;

  @JsonSetter("firstName")
  public void setFirstName(String value) {
    this.firstName = value;
    present.add("firstName");
  }

  public String getFirstName() {
    return firstName;
  }

  private String lastName;

  @JsonSetter("lastName")
  public void setLastName(String value) {
    this.lastName = value;
    present.add("lastName");
  }

  public String getLastName() {
    return lastName;
  }

  private String legalName;

  @JsonSetter("legalName")
  public void setLegalName(String value) {
    this.legalName = value;
    present.add("legalName");
  }

  public String getLegalName() {
    return legalName;
  }

  private CustomerType customerType;

  @JsonSetter("customerType")
  public void setCustomerType(CustomerType value) {
    this.customerType = value;
    present.add("customerType");
  }

  public CustomerType getCustomerType() {
    return customerType;
  }

  private LocalDate dateOfBirth;

  @JsonSetter("dateOfBirth")
  public void setDateOfBirth(LocalDate value) {
    this.dateOfBirth = value;
    present.add("dateOfBirth");
  }

  public LocalDate getDateOfBirth() {
    return dateOfBirth;
  }

  private String taxId;

  @JsonSetter("taxId")
  public void setTaxId(String value) {
    this.taxId = value;
    present.add("taxId");
  }

  public String getTaxId() {
    return taxId;
  }

  private String email;

  @JsonSetter("email")
  public void setEmail(String value) {
    this.email = value;
    present.add("email");
  }

  public String getEmail() {
    return email;
  }

  private String phone;

  @JsonSetter("phone")
  public void setPhone(String value) {
    this.phone = value;
    present.add("phone");
  }

  public String getPhone() {
    return phone;
  }

  @Valid private Address address;

  @JsonSetter("address")
  public void setAddress(Address value) {
    this.address = value;
    present.add("address");
  }

  public Address getAddress() {
    return address;
  }

  private RiskRating riskRating;

  @JsonSetter("riskRating")
  public void setRiskRating(RiskRating value) {
    this.riskRating = value;
    present.add("riskRating");
  }

  public RiskRating getRiskRating() {
    return riskRating;
  }

  private KycStatus kycStatus;

  @JsonSetter("kycStatus")
  public void setKycStatus(KycStatus value) {
    this.kycStatus = value;
    present.add("kycStatus");
  }

  public KycStatus getKycStatus() {
    return kycStatus;
  }

  public boolean has(String field) {
    return present.contains(field);
  }

  public void validate(boolean create) {
    if (create) {
      if (!present.contains("firstName"))
        throw new IllegalArgumentException("firstName is required");
      if (!present.contains("lastName")) throw new IllegalArgumentException("lastName is required");
      if (!present.contains("legalName"))
        throw new IllegalArgumentException("legalName is required");
      if (!present.contains("customerType"))
        throw new IllegalArgumentException("customerType is required");
      if (!present.contains("dateOfBirth"))
        throw new IllegalArgumentException("dateOfBirth is required");
      if (!present.contains("taxId")) throw new IllegalArgumentException("taxId is required");
      if (!present.contains("email")) throw new IllegalArgumentException("email is required");
      if (!present.contains("phone")) throw new IllegalArgumentException("phone is required");
      if (!present.contains("address")) throw new IllegalArgumentException("address is required");
      if (!present.contains("riskRating"))
        throw new IllegalArgumentException("riskRating is required");
      if (!present.contains("kycStatus"))
        throw new IllegalArgumentException("kycStatus is required");
    }
  }
}
