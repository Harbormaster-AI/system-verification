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
public class RepaymentScheduleRequest {
  private final Set<String> present = new HashSet<>();

  private Integer installmentNumber;

  @JsonSetter("installmentNumber")
  public void setInstallmentNumber(Integer value) {
    this.installmentNumber = value;
    present.add("installmentNumber");
  }

  public Integer getInstallmentNumber() {
    return installmentNumber;
  }

  private LocalDate dueDate;

  @JsonSetter("dueDate")
  public void setDueDate(LocalDate value) {
    this.dueDate = value;
    present.add("dueDate");
  }

  public LocalDate getDueDate() {
    return dueDate;
  }

  @Valid private Money principalDue;

  @JsonSetter("principalDue")
  public void setPrincipalDue(Money value) {
    this.principalDue = value;
    present.add("principalDue");
  }

  public Money getPrincipalDue() {
    return principalDue;
  }

  @Valid private Money interestDue;

  @JsonSetter("interestDue")
  public void setInterestDue(Money value) {
    this.interestDue = value;
    present.add("interestDue");
  }

  public Money getInterestDue() {
    return interestDue;
  }

  @Valid private Money totalDue;

  @JsonSetter("totalDue")
  public void setTotalDue(Money value) {
    this.totalDue = value;
    present.add("totalDue");
  }

  public Money getTotalDue() {
    return totalDue;
  }

  private InstallmentStatus status;

  @JsonSetter("status")
  public void setStatus(InstallmentStatus value) {
    this.status = value;
    present.add("status");
  }

  public InstallmentStatus getStatus() {
    return status;
  }

  public boolean has(String field) {
    return present.contains(field);
  }

  public void validate(boolean create) {
    if (create) {
      if (!present.contains("installmentNumber"))
        throw new IllegalArgumentException("installmentNumber is required");
      if (!present.contains("dueDate")) throw new IllegalArgumentException("dueDate is required");
      if (!present.contains("principalDue"))
        throw new IllegalArgumentException("principalDue is required");
      if (!present.contains("interestDue"))
        throw new IllegalArgumentException("interestDue is required");
      if (!present.contains("totalDue")) throw new IllegalArgumentException("totalDue is required");
      if (!present.contains("status")) throw new IllegalArgumentException("status is required");
    }
  }
}
