package com.globalbank.model;

import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;

public class IBAN {
  private String value;

  public IBAN() {}

  public String getValue() {
    return value;
  }

  public void setValue(String value) {
    this.value = value;
  }
}
