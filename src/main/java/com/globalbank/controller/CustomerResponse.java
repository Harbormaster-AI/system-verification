package com.globalbank.controller;

import com.globalbank.model.*;
import java.math.*;
import java.time.*;
import java.util.*;

public record CustomerResponse(
    String firstName,
    String lastName,
    String legalName,
    CustomerType customerType,
    LocalDate dateOfBirth,
    String taxId,
    String email,
    String phone,
    Address address,
    RiskRating riskRating,
    KycStatus kycStatus) {
  public static CustomerResponse from(Customer value) {
    return new CustomerResponse(
        value.getFirstName(),
        value.getLastName(),
        value.getLegalName(),
        value.getCustomerType(),
        value.getDateOfBirth(),
        value.getTaxId(),
        value.getEmail(),
        value.getPhone(),
        value.getAddress(),
        value.getRiskRating(),
        value.getKycStatus());
  }
}
