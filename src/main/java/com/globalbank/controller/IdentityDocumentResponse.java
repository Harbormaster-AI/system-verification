package com.globalbank.controller;

import com.globalbank.model.*;
import java.math.*;
import java.time.*;
import java.util.*;

public record IdentityDocumentResponse(
    IdentityDocumentType documentType,
    String documentNumber,
    String issuingCountry,
    LocalDate expirationDate) {
  public static IdentityDocumentResponse from(IdentityDocument value) {
    return new IdentityDocumentResponse(
        value.getDocumentType(),
        value.getDocumentNumber(),
        value.getIssuingCountry(),
        value.getExpirationDate());
  }
}
