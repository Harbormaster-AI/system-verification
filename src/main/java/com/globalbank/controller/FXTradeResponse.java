package com.globalbank.controller;

import com.globalbank.model.*;
import java.math.*;
import java.time.*;
import java.util.*;

public record FXTradeResponse(
    String tradeReference,
    LocalDate tradeDate,
    LocalDate settlementDate,
    Money amountSold,
    Money amountBought,
    BigDecimal rate,
    TradeStatus status) {
  public static FXTradeResponse from(FXTrade value) {
    return new FXTradeResponse(
        value.getTradeReference(),
        value.getTradeDate(),
        value.getSettlementDate(),
        value.getAmountSold(),
        value.getAmountBought(),
        value.getRate(),
        value.getStatus());
  }
}
