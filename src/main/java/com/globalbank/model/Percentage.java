package com.globalbank.model;

import java.math.*;
import java.time.*;
import java.util.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

public class Percentage {
  private BigDecimal value;

  public Percentage() {}
  public BigDecimal getValue() { return value; }
  public void setValue(BigDecimal value) { this.value = value; }
}
