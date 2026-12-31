package com.globalbank.controller;

import com.globalbank.model.*;
import java.math.*;
import java.time.*;
import java.util.*;

public record LoanAccountResponse(
    String loanNumber,
    LoanType loanType,
    Money principalAmount,
    Money outstandingPrincipal,
    Percentage interestRate,
    RateType rateType,
    InterestCompounding compounding,
    LoanStatus status,
    LocalDate originationDate,
    LocalDate maturityDate,
    Integer paymentDayOfMonth,
    String currency) {
  public static LoanAccountResponse from(LoanAccount value) {
    return new LoanAccountResponse(
        value.getLoanNumber(),
        value.getLoanType(),
        value.getPrincipalAmount(),
        value.getOutstandingPrincipal(),
        value.getInterestRate(),
        value.getRateType(),
        value.getCompounding(),
        value.getStatus(),
        value.getOriginationDate(),
        value.getMaturityDate(),
        value.getPaymentDayOfMonth(),
        value.getCurrency());
  }
}
