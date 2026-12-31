package com.globalbank.controller;

import com.globalbank.model.*;
import java.math.*;
import java.time.*;
import java.util.*;

public record StandingInstructionResponse(
    String instructionId,
    Money amount,
    StandingInstructionFrequency frequency,
    LocalDate nextExecutionDate,
    StandingInstructionStatus status) {
  public static StandingInstructionResponse from(StandingInstruction value) {
    return new StandingInstructionResponse(
        value.getInstructionId(),
        value.getAmount(),
        value.getFrequency(),
        value.getNextExecutionDate(),
        value.getStatus());
  }
}
