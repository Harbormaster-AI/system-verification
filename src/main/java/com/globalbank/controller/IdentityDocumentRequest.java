package com.globalbank.controller;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.globalbank.model.*;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;

@JsonIgnoreProperties(ignoreUnknown = false)
public class IdentityDocumentRequest {
  private final Set<String> present = new HashSet<>();

  private IdentityDocumentType documentType;

  @JsonSetter("documentType")
  public void setDocumentType(IdentityDocumentType value) {
    this.documentType = value;
    present.add("documentType");
  }

  public IdentityDocumentType getDocumentType() {
    return documentType;
  }

  private String documentNumber;

  @JsonSetter("documentNumber")
  public void setDocumentNumber(String value) {
    this.documentNumber = value;
    present.add("documentNumber");
  }

  public String getDocumentNumber() {
    return documentNumber;
  }

  private String issuingCountry;

  @JsonSetter("issuingCountry")
  public void setIssuingCountry(String value) {
    this.issuingCountry = value;
    present.add("issuingCountry");
  }

  public String getIssuingCountry() {
    return issuingCountry;
  }

  private LocalDate expirationDate;

  @JsonSetter("expirationDate")
  public void setExpirationDate(LocalDate value) {
    this.expirationDate = value;
    present.add("expirationDate");
  }

  public LocalDate getExpirationDate() {
    return expirationDate;
  }

  public boolean has(String field) {
    return present.contains(field);
  }

  public void validate(boolean create) {
    if (create) {
      if (!present.contains("documentType"))
        throw new IllegalArgumentException("documentType is required");
      if (!present.contains("documentNumber"))
        throw new IllegalArgumentException("documentNumber is required");
      if (!present.contains("issuingCountry"))
        throw new IllegalArgumentException("issuingCountry is required");
      if (!present.contains("expirationDate"))
        throw new IllegalArgumentException("expirationDate is required");
    }
  }
}
