package com.globalbank.controller;

import com.globalbank.model.*;
import java.math.*;
import java.time.*;
import java.util.*;

public record FeeChargeResponse(
  String feeCode  ,FeeType feeType  ,Money amount  ,LocalDate appliedOn) {
  public static FeeChargeResponse from(FeeCharge value) {
    return new FeeChargeResponse(
      value.getFeeCode()      ,value.getFeeType()      ,value.getAmount()      ,value.getAppliedOn()    );
  }
}
