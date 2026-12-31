package com.globalbank.controller;

import com.globalbank.model.*;
import java.math.*;
import java.time.*;
import java.util.*;

public record KycProfileResponse(
  String profileId  ,KycStatus status  ,LocalDate lastReviewedOn) {
  public static KycProfileResponse from(KycProfile value) {
    return new KycProfileResponse(
      value.getProfileId()      ,value.getStatus()      ,value.getLastReviewedOn()    );
  }
}
