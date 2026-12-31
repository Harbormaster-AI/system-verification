package com.globalbank.controller;

import com.globalbank.model.*;
import java.math.*;
import java.time.*;
import java.util.*;

public record ConsentResponse(
  ConsentType consentType  ,LocalDate grantedOn  ,LocalDate expiresOn  ,ConsentStatus status) {
  public static ConsentResponse from(Consent value) {
    return new ConsentResponse(
      value.getConsentType()      ,value.getGrantedOn()      ,value.getExpiresOn()      ,value.getStatus()    );
  }
}
