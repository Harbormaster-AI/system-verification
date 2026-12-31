package com.globalbank.controller;

import com.globalbank.model.*;
import java.math.*;
import java.time.*;
import java.util.*;

public record RepaymentScheduleResponse(
    Integer installmentNumber,
    LocalDate dueDate,
    Money principalDue,
    Money interestDue,
    Money totalDue,
    InstallmentStatus status) {
  public static RepaymentScheduleResponse from(RepaymentSchedule value) {
    return new RepaymentScheduleResponse(
        value.getInstallmentNumber(),
        value.getDueDate(),
        value.getPrincipalDue(),
        value.getInterestDue(),
        value.getTotalDue(),
        value.getStatus());
  }
}
