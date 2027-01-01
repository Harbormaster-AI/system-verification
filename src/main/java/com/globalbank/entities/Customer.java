package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.UUID;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

@Node("Customer")
public class Customer {
  @Id
  @Property("graphId")
  @JsonIgnore
  private String graphId = UUID.randomUUID().toString();

  @org.springframework.data.neo4j.core.schema.Property("firstName")
  private String firstName;

  @org.springframework.data.neo4j.core.schema.Property("lastName")
  private String lastName;

  @org.springframework.data.neo4j.core.schema.Property("legalName")
  private String legalName;

  @org.springframework.data.neo4j.core.schema.Property("customerType")
  private String customerType;

  @org.springframework.data.neo4j.core.schema.Property("dateOfBirth")
  private java.time.LocalDate dateOfBirth;

  @org.springframework.data.neo4j.core.schema.Property("taxId")
  private String taxId;

  @org.springframework.data.neo4j.core.schema.Property("email")
  private String email;

  @org.springframework.data.neo4j.core.schema.Property("phone")
  private String phone;

  @org.springframework.data.neo4j.core.schema.CompositeProperty(converter = AddressConverter.class)
  private Address address;

  @org.springframework.data.neo4j.core.schema.Property("riskRating")
  private String riskRating;

  @org.springframework.data.neo4j.core.schema.Property("kycStatus")
  private String kycStatus;

  public Customer() {}

  public String getGraphId() {
    return graphId;
  }

  public void setGraphId(String value) {
    graphId = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return graphId == null ? Map.of() : Map.of("self", "/graph/Customer/" + graphId);
  }

  public String getFirstName() {
    return firstName;
  }

  public void setFirstName(String value) {
    this.firstName = value;
  }

  public String getLastName() {
    return lastName;
  }

  public void setLastName(String value) {
    this.lastName = value;
  }

  public String getLegalName() {
    return legalName;
  }

  public void setLegalName(String value) {
    this.legalName = value;
  }

  public String getCustomerType() {
    return customerType;
  }

  public void setCustomerType(String value) {
    this.customerType = value;
  }

  public java.time.LocalDate getDateOfBirth() {
    return dateOfBirth;
  }

  public void setDateOfBirth(java.time.LocalDate value) {
    this.dateOfBirth = value;
  }

  public String getTaxId() {
    return taxId;
  }

  public void setTaxId(String value) {
    this.taxId = value;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String value) {
    this.email = value;
  }

  public String getPhone() {
    return phone;
  }

  public void setPhone(String value) {
    this.phone = value;
  }

  public Address getAddress() {
    return address;
  }

  public void setAddress(Address value) {
    this.address = value;
  }

  public String getRiskRating() {
    return riskRating;
  }

  public void setRiskRating(String value) {
    this.riskRating = value;
  }

  public String getKycStatus() {
    return kycStatus;
  }

  public void setKycStatus(String value) {
    this.kycStatus = value;
  }
}
