package com.globalbank.controller;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.globalbank.model.*;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;

@JsonIgnoreProperties(ignoreUnknown = false)
public class KycProfileRequest {
  private final Set<String> present = new HashSet<>();

  private String profileId;

  @JsonSetter("profileId")
  public void setProfileId(String value) {
    this.profileId = value;
    present.add("profileId");
  }

  public String getProfileId() {
    return profileId;
  }

  private KycStatus status;

  @JsonSetter("status")
  public void setStatus(KycStatus value) {
    this.status = value;
    present.add("status");
  }

  public KycStatus getStatus() {
    return status;
  }

  private LocalDate lastReviewedOn;

  @JsonSetter("lastReviewedOn")
  public void setLastReviewedOn(LocalDate value) {
    this.lastReviewedOn = value;
    present.add("lastReviewedOn");
  }

  public LocalDate getLastReviewedOn() {
    return lastReviewedOn;
  }

  public boolean has(String field) {
    return present.contains(field);
  }

  public void validate(boolean create) {
    if (create) {
      if (!present.contains("profileId"))
        throw new IllegalArgumentException("profileId is required");
      if (!present.contains("status")) throw new IllegalArgumentException("status is required");
      if (!present.contains("lastReviewedOn"))
        throw new IllegalArgumentException("lastReviewedOn is required");
    }
  }
}
