package com.globalbank.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "hm_RiskAssessment")
public class RiskAssessment {
  @Id @JsonIgnore private String id;

  private Integer score;
  private RiskRating rating;
  private LocalDate assessedOn;
  @JsonIgnore private String KycProfileId;

  public String getKycProfileId() {
    return KycProfileId;
  }

  public void setKycProfileId(String value) {
    this.KycProfileId = value;
  }

  public RiskAssessment() {}

  public String getId() {
    return id;
  }

  public void setId(String value) {
    this.id = value;
  }

  public Integer getScore() {
    return score;
  }

  public void setScore(Integer value) {
    this.score = value;
  }

  public RiskRating getRating() {
    return rating;
  }

  public void setRating(RiskRating value) {
    this.rating = value;
  }

  public LocalDate getAssessedOn() {
    return assessedOn;
  }

  public void setAssessedOn(LocalDate value) {
    this.assessedOn = value;
  }
}
