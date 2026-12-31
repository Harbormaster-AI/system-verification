package com.globalbank.controller;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.globalbank.model.*;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;

@JsonIgnoreProperties(ignoreUnknown = false)
public class ConsentRequest {
  private final Set<String> present = new HashSet<>();

  private ConsentType consentType;

  @JsonSetter("consentType")
  public void setConsentType(ConsentType value) {
    this.consentType = value;
    present.add("consentType");
  }

  public ConsentType getConsentType() {
    return consentType;
  }

  private LocalDate grantedOn;

  @JsonSetter("grantedOn")
  public void setGrantedOn(LocalDate value) {
    this.grantedOn = value;
    present.add("grantedOn");
  }

  public LocalDate getGrantedOn() {
    return grantedOn;
  }

  private LocalDate expiresOn;

  @JsonSetter("expiresOn")
  public void setExpiresOn(LocalDate value) {
    this.expiresOn = value;
    present.add("expiresOn");
  }

  public LocalDate getExpiresOn() {
    return expiresOn;
  }

  private ConsentStatus status;

  @JsonSetter("status")
  public void setStatus(ConsentStatus value) {
    this.status = value;
    present.add("status");
  }

  public ConsentStatus getStatus() {
    return status;
  }

  public boolean has(String field) {
    return present.contains(field);
  }

  public void validate(boolean create) {
    if (create) {
      if (!present.contains("consentType"))
        throw new IllegalArgumentException("consentType is required");
      if (!present.contains("grantedOn"))
        throw new IllegalArgumentException("grantedOn is required");
      if (!present.contains("expiresOn"))
        throw new IllegalArgumentException("expiresOn is required");
      if (!present.contains("status")) throw new IllegalArgumentException("status is required");
    }
  }
}
