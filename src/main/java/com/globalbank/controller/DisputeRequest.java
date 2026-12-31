package com.globalbank.controller;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.globalbank.model.*;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;

@JsonIgnoreProperties(ignoreUnknown = false)
public class DisputeRequest {
  private final Set<String> present = new HashSet<>();

  private String disputeReference;

  @JsonSetter("disputeReference")
  public void setDisputeReference(String value) {
    this.disputeReference = value;
    present.add("disputeReference");
  }

  public String getDisputeReference() {
    return disputeReference;
  }

  private LocalDate raisedOn;

  @JsonSetter("raisedOn")
  public void setRaisedOn(LocalDate value) {
    this.raisedOn = value;
    present.add("raisedOn");
  }

  public LocalDate getRaisedOn() {
    return raisedOn;
  }

  private String reason;

  @JsonSetter("reason")
  public void setReason(String value) {
    this.reason = value;
    present.add("reason");
  }

  public String getReason() {
    return reason;
  }

  private DisputeStatus status;

  @JsonSetter("status")
  public void setStatus(DisputeStatus value) {
    this.status = value;
    present.add("status");
  }

  public DisputeStatus getStatus() {
    return status;
  }

  public boolean has(String field) {
    return present.contains(field);
  }

  public void validate(boolean create) {
    if (create) {
      if (!present.contains("disputeReference"))
        throw new IllegalArgumentException("disputeReference is required");
      if (!present.contains("raisedOn")) throw new IllegalArgumentException("raisedOn is required");
      if (!present.contains("reason")) throw new IllegalArgumentException("reason is required");
      if (!present.contains("status")) throw new IllegalArgumentException("status is required");
    }
  }
}
