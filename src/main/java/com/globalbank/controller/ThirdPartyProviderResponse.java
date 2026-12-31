package com.globalbank.controller;

import com.globalbank.model.*;
import java.math.*;
import java.time.*;
import java.util.*;

public record ThirdPartyProviderResponse(
  String name  ,String registrationId  ,String website) {
  public static ThirdPartyProviderResponse from(ThirdPartyProvider value) {
    return new ThirdPartyProviderResponse(
      value.getName()      ,value.getRegistrationId()      ,value.getWebsite()    );
  }
}
