package com.globalbank.controller;

import com.globalbank.model.*;
import java.math.*;
import java.time.*;
import java.util.*;

public record BankResponse(
    String name, String legalName, BIC swiftBic, String headquartersCountry, String website) {
  public static BankResponse from(Bank value) {
    return new BankResponse(
        value.getName(),
        value.getLegalName(),
        value.getSwiftBic(),
        value.getHeadquartersCountry(),
        value.getWebsite());
  }
}
