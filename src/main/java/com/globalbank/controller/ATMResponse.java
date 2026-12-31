package com.globalbank.controller;

import com.globalbank.model.*;
import java.math.*;
import java.time.*;
import java.util.*;

public record ATMResponse(
  String terminalId  ,Address location  ,ATMStatus status) {
  public static ATMResponse from(ATM value) {
    return new ATMResponse(
      value.getTerminalId()      ,value.getLocation()      ,value.getStatus()    );
  }
}
