package com.globalbank.controller;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.globalbank.model.*;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;

@JsonIgnoreProperties(ignoreUnknown = false)
public class ThirdPartyProviderRequest {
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

  private String registrationId;

  @JsonSetter("registrationId")
  public void setRegistrationId(String value) {
    this.registrationId = value;
    present.add("registrationId");
  }

  public String getRegistrationId() {
    return registrationId;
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
      if (!present.contains("registrationId"))
        throw new IllegalArgumentException("registrationId is required");
      if (!present.contains("website")) throw new IllegalArgumentException("website is required");
    }
  }
}
