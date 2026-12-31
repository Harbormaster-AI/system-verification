package com.globalbank.controller;

import com.globalbank.model.*;
import java.math.*;
import java.time.*;
import java.util.*;

public record DisputeResponse(
  String disputeReference  ,LocalDate raisedOn  ,String reason  ,DisputeStatus status) {
  public static DisputeResponse from(Dispute value) {
    return new DisputeResponse(
      value.getDisputeReference()      ,value.getRaisedOn()      ,value.getReason()      ,value.getStatus()    );
  }
}
