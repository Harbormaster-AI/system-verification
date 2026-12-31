package com.globalbank.controller;

import com.globalbank.model.*;
import java.math.*;
import java.time.*;
import java.util.*;

public record ExchangeRateResponse(
    String baseCurrency, String counterCurrency, BigDecimal rate, LocalDate asOf, String source) {
  public static ExchangeRateResponse from(ExchangeRate value) {
    return new ExchangeRateResponse(
        value.getBaseCurrency(),
        value.getCounterCurrency(),
        value.getRate(),
        value.getAsOf(),
        value.getSource());
  }
}
