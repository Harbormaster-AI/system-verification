package com.globalbank.controller;

import com.globalbank.model.*;
import java.math.*;
import java.time.*;
import java.util.*;

public record TransactionResponse(
    LocalDate bookingDate,
    LocalDate valueDate,
    Money amount,
    TransactionDirection direction,
    TransactionType transactionType,
    TransactionStatus status,
    String description,
    ChannelType channel) {
  public static TransactionResponse from(Transaction value) {
    return new TransactionResponse(
        value.getBookingDate(),
        value.getValueDate(),
        value.getAmount(),
        value.getDirection(),
        value.getTransactionType(),
        value.getStatus(),
        value.getDescription(),
        value.getChannel());
  }
}
