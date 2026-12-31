package com.globalbank.model;

import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;

public class BIC {
  private String value;

  public BIC() {}

  public String getValue() {
    return value;
  }

  public void setValue(String value) {
    this.value = value;
  }
}
