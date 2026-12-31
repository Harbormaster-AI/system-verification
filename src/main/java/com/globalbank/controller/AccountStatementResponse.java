package com.globalbank.controller;

import com.globalbank.model.*;
import java.math.*;
import java.time.*;
import java.util.*;

public record AccountStatementResponse(
    String statementNumber,
    LocalDate periodStart,
    LocalDate periodEnd,
    Money openingBalance,
    Money closingBalance,
    StatementDeliveryMethod deliveryMethod) {
  public static AccountStatementResponse from(AccountStatement value) {
    return new AccountStatementResponse(
        value.getStatementNumber(),
        value.getPeriodStart(),
        value.getPeriodEnd(),
        value.getOpeningBalance(),
        value.getClosingBalance(),
        value.getDeliveryMethod());
  }
}
