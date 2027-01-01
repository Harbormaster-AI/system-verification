package com.globalbank.entities;

import java.math.*;
import java.time.*;
import java.util.*;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

@Embeddable
@Access(AccessType.FIELD)
public class Money {
  @Column(name = "attr_amount", nullable = true)
  private BigDecimal amount;
  @Column(name = "attr_currency", nullable = true)
  private String currency;
  public Money() {}
  public BigDecimal getAmount() { return amount; }
  public void setAmount(BigDecimal value) { this.amount = value; }
  public String getCurrency() { return currency; }
  public void setCurrency(String value) { this.currency = value; }
  @Override public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null || getClass() != other.getClass()) return false;
    Money that = (Money) other;
    return Objects.equals(amount, that.amount) && Objects.equals(currency, that.currency);
  }
  @Override public int hashCode() {
    return Objects.hash(amount, currency);
  }
}
