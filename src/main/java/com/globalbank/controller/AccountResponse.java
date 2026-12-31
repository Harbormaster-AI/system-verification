package com.globalbank.controller;

import com.globalbank.model.*;
import java.math.*;
import java.time.*;
import java.util.*;

public record AccountResponse(
    AccountNumber accountNumber,
    IBAN iban,
    String accountName,
    AccountType accountType,
    AccountOwnershipType ownershipType,
    String currency,
    AccountStatus status,
    LocalDate openedOn,
    LocalDate closedOn) {
  public static AccountResponse from(Account value) {
    return new AccountResponse(
        value.getAccountNumber(),
        value.getIban(),
        value.getAccountName(),
        value.getAccountType(),
        value.getOwnershipType(),
        value.getCurrency(),
        value.getStatus(),
        value.getOpenedOn(),
        value.getClosedOn());
  }
}
