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
public class BankRequest {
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

  private String legalName;

  @JsonSetter("legalName")
  public void setLegalName(String value) {
    this.legalName = value;
    present.add("legalName");
  }

  public String getLegalName() {
    return legalName;
  }

  @Valid private BIC swiftBic;

  @JsonSetter("swiftBic")
  public void setSwiftBic(BIC value) {
    this.swiftBic = value;
    present.add("swiftBic");
  }

  public BIC getSwiftBic() {
    return swiftBic;
  }

  private String headquartersCountry;

  @JsonSetter("headquartersCountry")
  public void setHeadquartersCountry(String value) {
    this.headquartersCountry = value;
    present.add("headquartersCountry");
  }

  public String getHeadquartersCountry() {
    return headquartersCountry;
  }

  private String website;

  @JsonSetter("website")
  public void setWebsite(String value) {
    this.website = value;
    present.add("website");
  }

  public String getWebsite() {
    return website;
  }

  public boolean has(String field) {
    return present.contains(field);
  }

  public void validate(boolean create) {
    if (create) {
      if (!present.contains("name")) throw new IllegalArgumentException("name is required");
      if (!present.contains("legalName"))
        throw new IllegalArgumentException("legalName is required");
      if (!present.contains("swiftBic")) throw new IllegalArgumentException("swiftBic is required");
      if (!present.contains("headquartersCountry"))
        throw new IllegalArgumentException("headquartersCountry is required");
      if (!present.contains("website")) throw new IllegalArgumentException("website is required");
    }
  }
}
