package com.globalbank.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;

@Embeddable
@Access(AccessType.FIELD)
public class AccountNumber {
  @Column(name = "attr_value", nullable = true)
  private String value;

  public AccountNumber() {}

  public String getValue() {
    return value;
  }

  public void setValue(String value) {
    this.value = value;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null || getClass() != other.getClass()) return false;
    AccountNumber that = (AccountNumber) other;
    return Objects.equals(value, that.value);
  }

  @Override
  public int hashCode() {
    return Objects.hash(value);
  }
}
