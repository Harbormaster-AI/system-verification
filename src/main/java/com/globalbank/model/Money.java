package com.globalbank.model;

import java.math.*;
import java.time.*;
import java.util.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

public class Money {
  private BigDecimal amount;
  private String currency;

  public Money() {}
  public BigDecimal getAmount() { return amount; }
  public void setAmount(BigDecimal value) { this.amount = value; }
  public String getCurrency() { return currency; }
  public void setCurrency(String value) { this.currency = value; }
}
