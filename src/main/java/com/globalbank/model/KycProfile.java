package com.globalbank.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "hm_KycProfile")
public class KycProfile {
  @Id @JsonIgnore private String id;

  private String profileId;
  private KycStatus status;
  private LocalDate lastReviewedOn;
  @JsonIgnore private String CustomerId;

  public String getCustomerId() {
    return CustomerId;
  }

  public void setCustomerId(String value) {
    this.CustomerId = value;
  }

  @JsonIgnore private List<String> IdentityDocumentsIds = new ArrayList<>();

  public List<String> getIdentityDocumentsIds() {
    return IdentityDocumentsIds;
  }

  public void setIdentityDocumentsIds(List<String> value) {
    this.IdentityDocumentsIds = value;
  }

  @JsonIgnore private List<String> RiskAssessmentsIds = new ArrayList<>();

  public List<String> getRiskAssessmentsIds() {
    return RiskAssessmentsIds;
  }

  public void setRiskAssessmentsIds(List<String> value) {
    this.RiskAssessmentsIds = value;
  }

  @JsonIgnore private List<String> ScreeningsIds = new ArrayList<>();

  public List<String> getScreeningsIds() {
    return ScreeningsIds;
  }

  public void setScreeningsIds(List<String> value) {
    this.ScreeningsIds = value;
  }

  public KycProfile() {}

  public String getId() {
    return id;
  }

  public void setId(String value) {
    this.id = value;
  }

  public String getProfileId() {
    return profileId;
  }

  public void setProfileId(String value) {
    this.profileId = value;
  }

  public KycStatus getStatus() {
    return status;
  }

  public void setStatus(KycStatus value) {
    this.status = value;
  }

  public LocalDate getLastReviewedOn() {
    return lastReviewedOn;
  }

  public void setLastReviewedOn(LocalDate value) {
    this.lastReviewedOn = value;
  }
}
