package com.globalbank.controller;

import com.globalbank.model.*;
import java.math.*;
import java.time.*;
import java.util.*;

public record FundsTransferResponse(
    String transferReference,
    Money amount,
    LocalDate requestedDate,
    LocalDate executionDate,
    PaymentMethod method,
    PaymentStatus status,
    String purpose,
    Money feeAmount) {
  public static FundsTransferResponse from(FundsTransfer value) {
    return new FundsTransferResponse(
        value.getTransferReference(),
        value.getAmount(),
        value.getRequestedDate(),
        value.getExecutionDate(),
        value.getMethod(),
        value.getStatus(),
        value.getPurpose(),
        value.getFeeAmount());
  }
}
