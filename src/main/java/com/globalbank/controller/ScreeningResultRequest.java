package com.globalbank.controller;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.globalbank.model.*;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;

@JsonIgnoreProperties(ignoreUnknown = false)
public class ScreeningResultRequest {
  private final Set<String> present = new HashSet<>();

  private LocalDate screeningDate;

  @JsonSetter("screeningDate")
  public void setScreeningDate(LocalDate value) {
    this.screeningDate = value;
    present.add("screeningDate");
  }

  public LocalDate getScreeningDate() {
    return screeningDate;
  }

  private ScreeningOutcome outcome;

  @JsonSetter("outcome")
  public void setOutcome(ScreeningOutcome value) {
    this.outcome = value;
    present.add("outcome");
  }

  public ScreeningOutcome getOutcome() {
    return outcome;
  }

  private String provider;

  @JsonSetter("provider")
  public void setProvider(String value) {
    this.provider = value;
    present.add("provider");
  }

  public String getProvider() {
    return provider;
  }

  public boolean has(String field) {
    return present.contains(field);
  }

  public void validate(boolean create) {
    if (create) {
      if (!present.contains("screeningDate"))
        throw new IllegalArgumentException("screeningDate is required");
      if (!present.contains("outcome")) throw new IllegalArgumentException("outcome is required");
      if (!present.contains("provider")) throw new IllegalArgumentException("provider is required");
    }
  }
}
