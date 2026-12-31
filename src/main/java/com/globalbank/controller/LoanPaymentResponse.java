package com.globalbank.controller;

import com.globalbank.model.*;
import java.math.*;
import java.time.*;
import java.util.*;

public record LoanPaymentResponse(
    String paymentReference,
    Money amount,
    LocalDate paymentDate,
    PaymentMethod method,
    PaymentStatus status) {
  public static LoanPaymentResponse from(LoanPayment value) {
    return new LoanPaymentResponse(
        value.getPaymentReference(),
        value.getAmount(),
        value.getPaymentDate(),
        value.getMethod(),
        value.getStatus());
  }
}
