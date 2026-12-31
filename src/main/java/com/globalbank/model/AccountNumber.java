package com.globalbank.model;

import java.math.*;
import java.time.*;
import java.util.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

public class AccountNumber {
  private String value;

  public AccountNumber() {}
  public String getValue() { return value; }
  public void setValue(String value) { this.value = value; }
}
