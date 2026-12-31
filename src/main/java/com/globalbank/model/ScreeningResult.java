package com.globalbank.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "hm_ScreeningResult")
public class ScreeningResult {
  @Id @JsonIgnore private String id;

  private LocalDate screeningDate;
  private ScreeningOutcome outcome;
  private String provider;
  @JsonIgnore private String KycProfileId;

  public String getKycProfileId() {
    return KycProfileId;
  }

  public void setKycProfileId(String value) {
    this.KycProfileId = value;
  }

  public ScreeningResult() {}

  public String getId() {
    return id;
  }

  public void setId(String value) {
    this.id = value;
  }

  public LocalDate getScreeningDate() {
    return screeningDate;
  }

  public void setScreeningDate(LocalDate value) {
    this.screeningDate = value;
  }

  public ScreeningOutcome getOutcome() {
    return outcome;
  }

  public void setOutcome(ScreeningOutcome value) {
    this.outcome = value;
  }

  public String getProvider() {
    return provider;
  }

  public void setProvider(String value) {
    this.provider = value;
  }
}
