package com.globalbank.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "hm_IdentityDocument")
public class IdentityDocument {
  @Id @JsonIgnore private String id;

  private IdentityDocumentType documentType;
  private String documentNumber;
  private String issuingCountry;
  private LocalDate expirationDate;
  @JsonIgnore private String KycProfileId;

  public String getKycProfileId() {
    return KycProfileId;
  }

  public void setKycProfileId(String value) {
    this.KycProfileId = value;
  }

  public IdentityDocument() {}

  public String getId() {
    return id;
  }

  public void setId(String value) {
    this.id = value;
  }

  public IdentityDocumentType getDocumentType() {
    return documentType;
  }

  public void setDocumentType(IdentityDocumentType value) {
    this.documentType = value;
  }

  public String getDocumentNumber() {
    return documentNumber;
  }

  public void setDocumentNumber(String value) {
    this.documentNumber = value;
  }

  public String getIssuingCountry() {
    return issuingCountry;
  }

  public void setIssuingCountry(String value) {
    this.issuingCountry = value;
  }

  public LocalDate getExpirationDate() {
    return expirationDate;
  }

  public void setExpirationDate(LocalDate value) {
    this.expirationDate = value;
  }
}
