package com.globalbank.controller;

import com.globalbank.model.*;
import java.math.*;
import java.time.*;
import java.util.*;

public record ExternalAccountResponse(
    String name, IBAN iban, AccountNumber accountNumber, BIC bic, String bankName, String country) {
  public static ExternalAccountResponse from(ExternalAccount value) {
    return new ExternalAccountResponse(
        value.getName(),
        value.getIban(),
        value.getAccountNumber(),
        value.getBic(),
        value.getBankName(),
        value.getCountry());
  }
}
