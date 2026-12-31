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
public class BranchRequest {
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

  private String branchCode;

  @JsonSetter("branchCode")
  public void setBranchCode(String value) {
    this.branchCode = value;
    present.add("branchCode");
  }

  public String getBranchCode() {
    return branchCode;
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

  private String phone;

  @JsonSetter("phone")
  public void setPhone(String value) {
    this.phone = value;
    present.add("phone");
  }

  public String getPhone() {
    return phone;
  }

  private String openingHours;

  @JsonSetter("openingHours")
  public void setOpeningHours(String value) {
    this.openingHours = value;
    present.add("openingHours");
  }

  public String getOpeningHours() {
    return openingHours;
  }

  public boolean has(String field) {
    return present.contains(field);
  }

  public void validate(boolean create) {
    if (create) {
      if (!present.contains("name")) throw new IllegalArgumentException("name is required");
      if (!present.contains("branchCode"))
        throw new IllegalArgumentException("branchCode is required");
      if (!present.contains("address")) throw new IllegalArgumentException("address is required");
      if (!present.contains("phone")) throw new IllegalArgumentException("phone is required");
      if (!present.contains("openingHours"))
        throw new IllegalArgumentException("openingHours is required");
    }
  }
}
