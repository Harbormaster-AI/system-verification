package com.globalbank.controller;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.globalbank.model.*;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;

@JsonIgnoreProperties(ignoreUnknown = false)
public class RiskAssessmentRequest {
  private final Set<String> present = new HashSet<>();

  private Integer score;

  @JsonSetter("score")
  public void setScore(Integer value) {
    this.score = value;
    present.add("score");
  }

  public Integer getScore() {
    return score;
  }

  private RiskRating rating;

  @JsonSetter("rating")
  public void setRating(RiskRating value) {
    this.rating = value;
    present.add("rating");
  }

  public RiskRating getRating() {
    return rating;
  }

  private LocalDate assessedOn;

  @JsonSetter("assessedOn")
  public void setAssessedOn(LocalDate value) {
    this.assessedOn = value;
    present.add("assessedOn");
  }

  public LocalDate getAssessedOn() {
    return assessedOn;
  }

  public boolean has(String field) {
    return present.contains(field);
  }

  public void validate(boolean create) {
    if (create) {
      if (!present.contains("score")) throw new IllegalArgumentException("score is required");
      if (!present.contains("rating")) throw new IllegalArgumentException("rating is required");
      if (!present.contains("assessedOn"))
        throw new IllegalArgumentException("assessedOn is required");
    }
  }
}
