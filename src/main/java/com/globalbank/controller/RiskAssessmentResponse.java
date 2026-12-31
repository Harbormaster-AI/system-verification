package com.globalbank.controller;

import com.globalbank.model.*;
import java.math.*;
import java.time.*;
import java.util.*;

public record RiskAssessmentResponse(
  Integer score  ,RiskRating rating  ,LocalDate assessedOn) {
  public static RiskAssessmentResponse from(RiskAssessment value) {
    return new RiskAssessmentResponse(
      value.getScore()      ,value.getRating()      ,value.getAssessedOn()    );
  }
}
