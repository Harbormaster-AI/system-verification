package com.globalbank.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "hm_ATM")
public class ATM {
  @Id @JsonIgnore private String id;

  private String terminalId;
  @Valid private Address location;
  private ATMStatus status;
  @JsonIgnore private String BranchId;

  public String getBranchId() {
    return BranchId;
  }

  public void setBranchId(String value) {
    this.BranchId = value;
  }

  public ATM() {}

  public String getId() {
    return id;
  }

  public void setId(String value) {
    this.id = value;
  }

  public String getTerminalId() {
    return terminalId;
  }

  public void setTerminalId(String value) {
    this.terminalId = value;
  }

  public Address getLocation() {
    return location;
  }

  public void setLocation(Address value) {
    this.location = value;
  }

  public ATMStatus getStatus() {
    return status;
  }

  public void setStatus(ATMStatus value) {
    this.status = value;
  }
}
