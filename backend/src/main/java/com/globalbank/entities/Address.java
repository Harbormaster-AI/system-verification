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
public class Address {
  @Column(name = "attr_street", nullable = true)
  private String street;
  @Column(name = "attr_city", nullable = true)
  private String city;
  @Column(name = "attr_state", nullable = true)
  private String state;
  @Column(name = "attr_postalCode", nullable = true)
  private String postalCode;
  @Column(name = "attr_country", nullable = true)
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
  @Override public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null || getClass() != other.getClass()) return false;
    Address that = (Address) other;
    return Objects.equals(street, that.street) && Objects.equals(city, that.city) && Objects.equals(state, that.state) && Objects.equals(postalCode, that.postalCode) && Objects.equals(country, that.country);
  }
  @Override public int hashCode() {
    return Objects.hash(street, city, state, postalCode, country);
  }
}
