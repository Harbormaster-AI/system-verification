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
public class CollateralRequest {
  private final Set<String> present = new HashSet<>();

  private String collateralIdentifier;

  @JsonSetter("collateralIdentifier")
  public void setCollateralIdentifier(String value) {
    this.collateralIdentifier = value;
    present.add("collateralIdentifier");
  }

  public String getCollateralIdentifier() {
    return collateralIdentifier;
  }

  private CollateralType collateralType;

  @JsonSetter("collateralType")
  public void setCollateralType(CollateralType value) {
    this.collateralType = value;
    present.add("collateralType");
  }

  public CollateralType getCollateralType() {
    return collateralType;
  }

  @Valid private Money appraisedValue;

  @JsonSetter("appraisedValue")
  public void setAppraisedValue(Money value) {
    this.appraisedValue = value;
    present.add("appraisedValue");
  }

  public Money getAppraisedValue() {
    return appraisedValue;
  }

  private String description;

  @JsonSetter("description")
  public void setDescription(String value) {
    this.description = value;
    present.add("description");
  }

  public String getDescription() {
    return description;
  }

  @Valid private Address location;

  @JsonSetter("location")
  public void setLocation(Address value) {
    this.location = value;
    present.add("location");
  }

  public Address getLocation() {
    return location;
  }

  public boolean has(String field) {
    return present.contains(field);
  }

  public void validate(boolean create) {
    if (create) {
      if (!present.contains("collateralIdentifier"))
        throw new IllegalArgumentException("collateralIdentifier is required");
      if (!present.contains("collateralType"))
        throw new IllegalArgumentException("collateralType is required");
      if (!present.contains("appraisedValue"))
        throw new IllegalArgumentException("appraisedValue is required");
      if (!present.contains("description"))
        throw new IllegalArgumentException("description is required");
      if (!present.contains("location")) throw new IllegalArgumentException("location is required");
    }
  }
}
