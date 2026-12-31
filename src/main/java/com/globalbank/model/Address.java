package com.globalbank.model;

import java.math.*;
import java.time.*;
import java.util.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

public class Address {
  private String street;
  private String city;
  private String state;
  private String postalCode;
  private String country;

  public Address() {}
  public String getStreet() { return street; }
  public void setStreet(String value) { this.street = value; }
  public String getCity() { return city; }
  public void setCity(String value) { this.city = value; }
  public String getState() { return state; }
  public void setState(String value) { this.state = value; }
  public String getPostalCode() { return postalCode; }
  public void setPostalCode(String value) { this.postalCode = value; }
  public String getCountry() { return country; }
  public void setCountry(String value) { this.country = value; }
}
