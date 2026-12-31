package com.globalbank.controller;

import com.globalbank.model.*;
import java.math.*;
import java.time.*;
import java.util.*;

public record ScreeningResultResponse(
  LocalDate screeningDate  ,ScreeningOutcome outcome  ,String provider) {
  public static ScreeningResultResponse from(ScreeningResult value) {
    return new ScreeningResultResponse(
      value.getScreeningDate()      ,value.getOutcome()      ,value.getProvider()    );
  }
}
