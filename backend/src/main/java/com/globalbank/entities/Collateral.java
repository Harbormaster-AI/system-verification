package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;

@Entity
@Table(name = "hm_Collateral")
@Access(AccessType.FIELD)
public class Collateral {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JsonIgnore
  private Long id;

  @Column(name = "attr_collateralIdentifier", nullable = true)
  private String collateralIdentifier;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_collateralType", nullable = true)
  private CollateralType collateralType;

  @Valid
  @Embedded
  @AttributeOverrides({
    @AttributeOverride(
        name = "amount",
        column = @Column(name = "attr_appraisedValue_amount", nullable = true)),
    @AttributeOverride(
        name = "currency",
        column = @Column(name = "attr_appraisedValue_currency", nullable = true))
  })
  private Money appraisedValue;

  @Column(name = "attr_description", nullable = true)
  private String description;

  @Valid
  @Embedded
  @AttributeOverrides({
    @AttributeOverride(
        name = "street",
        column = @Column(name = "attr_location_street", nullable = true)),
    @AttributeOverride(
        name = "city",
        column = @Column(name = "attr_location_city", nullable = true)),
    @AttributeOverride(
        name = "state",
        column = @Column(name = "attr_location_state", nullable = true)),
    @AttributeOverride(
        name = "postalCode",
        column = @Column(name = "attr_location_postalCode", nullable = true)),
    @AttributeOverride(
        name = "country",
        column = @Column(name = "attr_location_country", nullable = true))
  })
  private Address location;

  @JsonIgnore
  @ManyToOne(optional = false)
  @JoinColumn(name = "ref_LoanAccount")
  private LoanAccount LoanAccount;

  public LoanAccount getLoanAccount() {
    return LoanAccount;
  }

  public void setLoanAccount(LoanAccount value) {
    this.LoanAccount = value;
  }

  public Collateral() {}

  @JsonIgnore
  public Long getId() {
    return id;
  }

  public void setId(Long value) {
    this.id = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return id == null ? Map.of() : Map.of("self", "/api/domain/collateral/" + id);
  }

  public String getCollateralIdentifier() {
    return collateralIdentifier;
  }

  public void setCollateralIdentifier(String value) {
    this.collateralIdentifier = value;
  }

  public CollateralType getCollateralType() {
    return collateralType;
  }

  public void setCollateralType(CollateralType value) {
    this.collateralType = value;
  }

  public Money getAppraisedValue() {
    return appraisedValue;
  }

  public void setAppraisedValue(Money value) {
    this.appraisedValue = value;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String value) {
    this.description = value;
  }

  public Address getLocation() {
    return location;
  }

  public void setLocation(Address value) {
    this.location = value;
  }
}
