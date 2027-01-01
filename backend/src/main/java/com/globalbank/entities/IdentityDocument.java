package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;

@Entity
@Table(name = "hm_IdentityDocument")
@Access(AccessType.FIELD)
public class IdentityDocument {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JsonIgnore
  private Long id;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_documentType", nullable = true)
  private IdentityDocumentType documentType;

  @Column(name = "attr_documentNumber", nullable = true)
  private String documentNumber;

  @Column(name = "attr_issuingCountry", nullable = true)
  private String issuingCountry;

  @Column(name = "attr_expirationDate", nullable = true)
  private LocalDate expirationDate;

  @JsonIgnore
  @ManyToOne(optional = false)
  @JoinColumn(name = "ref_KycProfile")
  private KycProfile KycProfile;

  public KycProfile getKycProfile() {
    return KycProfile;
  }

  public void setKycProfile(KycProfile value) {
    this.KycProfile = value;
  }

  public IdentityDocument() {}

  @JsonIgnore
  public Long getId() {
    return id;
  }

  public void setId(Long value) {
    this.id = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return id == null ? Map.of() : Map.of("self", "/api/domain/identityDocument/" + id);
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
