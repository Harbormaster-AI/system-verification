package com.globalbank.controller;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.globalbank.model.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;

@JsonIgnoreProperties(ignoreUnknown = false)
public class ATMRequest {
  private final Set<String> present = new HashSet<>();

  private String terminalId;

  @JsonSetter("terminalId")
  public void setTerminalId(String value) {
    this.terminalId = value;
    present.add("terminalId");
  }

  public String getTerminalId() {
    return terminalId;
  }

  @Valid private Address location;

  @JsonSetter("location")
  public void setLocation(Address value) {
    this.location = value;
    present.add("location");
  }

  public Address getLocation() {
    return location;
  }

  private ATMStatus status;

  @JsonSetter("status")
  public void setStatus(ATMStatus value) {
    this.status = value;
    present.add("status");
  }

  public ATMStatus getStatus() {
    return status;
  }

  public boolean has(String field) {
    return present.contains(field);
  }

  public void validate(boolean create) {
    if (create) {
      if (!present.contains("terminalId"))
        throw new IllegalArgumentException("terminalId is required");
      if (!present.contains("location")) throw new IllegalArgumentException("location is required");
      if (!present.contains("status")) throw new IllegalArgumentException("status is required");
    }
  }
}
