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
@Table(name = "hm_ATM")
@Access(AccessType.FIELD)
public class ATM {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JsonIgnore
  private Long id;

  @Column(name = "attr_terminalId", nullable = true)
  private String terminalId;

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

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_status", nullable = true)
  private ATMStatus status;

  @JsonIgnore
  @ManyToOne(optional = false)
  @JoinColumn(name = "ref_Branch")
  private Branch Branch;

  public Branch getBranch() {
    return Branch;
  }

  public void setBranch(Branch value) {
    this.Branch = value;
  }

  public ATM() {}

  @JsonIgnore
  public Long getId() {
    return id;
  }

  public void setId(Long value) {
    this.id = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return id == null ? Map.of() : Map.of("self", "/api/domain/aTM/" + id);
  }

  public String getTerminalId() {
    return terminalId;
  }

  public void setTerminalId(String value) {
    this.terminalId = value;
  }

  public Address getLocation() {
    return location;
  }

  public void setLocation(Address value) {
    this.location = value;
  }

  public ATMStatus getStatus() {
    return status;
  }

  public void setStatus(ATMStatus value) {
    this.status = value;
  }
}
