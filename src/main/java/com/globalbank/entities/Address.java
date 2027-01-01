package com.globalbank.entities;

public class Address {
  @org.springframework.data.neo4j.core.schema.Property("street")
  private String street;

  @org.springframework.data.neo4j.core.schema.Property("city")
  private String city;

  @org.springframework.data.neo4j.core.schema.Property("state")
  private String state;

  @org.springframework.data.neo4j.core.schema.Property("postalCode")
  private String postalCode;

  @org.springframework.data.neo4j.core.schema.Property("country")
  private String country;

  public Address() {}

  public String getStreet() {
    return street;
  }

  public void setStreet(String value) {
    this.street = value;
  }

  public String getCity() {
    return city;
  }

  public void setCity(String value) {
    this.city = value;
  }

  public String getState() {
    return state;
  }

  public void setState(String value) {
    this.state = value;
  }

  public String getPostalCode() {
    return postalCode;
  }

  public void setPostalCode(String value) {
    this.postalCode = value;
  }

  public String getCountry() {
    return country;
  }

  public void setCountry(String value) {
    this.country = value;
  }
}
