package com.globalbank.controller;

import com.globalbank.model.*;
import java.math.*;
import java.time.*;
import java.util.*;

public record PaymentCardResponse(
    CardPAN cardNumber,
    CardType cardType,
    CardStatus cardStatus,
    String embossedName,
    Integer expiryMonth,
    Integer expiryYear,
    CardNetwork network) {
  public static PaymentCardResponse from(PaymentCard value) {
    return new PaymentCardResponse(
        value.getCardNumber(),
        value.getCardType(),
        value.getCardStatus(),
        value.getEmbossedName(),
        value.getExpiryMonth(),
        value.getExpiryYear(),
        value.getNetwork());
  }
}
