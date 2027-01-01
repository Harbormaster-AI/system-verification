package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;

@Entity
@Table(name = "hm_ThirdPartyProvider")
@Access(AccessType.FIELD)
public class ThirdPartyProvider {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JsonIgnore
  private Long id;

  @Column(name = "attr_name", nullable = true)
  private String name;

  @Column(name = "attr_registrationId", nullable = true)
  private String registrationId;

  @Column(name = "attr_website", nullable = true)
  private String website;

  @JsonIgnore
  @ManyToOne(optional = false)
  @JoinColumn(name = "ref_Bank")
  private Bank Bank;

  public Bank getBank() {
    return Bank;
  }

  public void setBank(Bank value) {
    this.Bank = value;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_ThirdPartyProvider_Consents",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<Consent> Consents = new ArrayList<>();

  public List<Consent> getConsents() {
    return Consents;
  }

  public ThirdPartyProvider() {}

  @JsonIgnore
  public Long getId() {
    return id;
  }

  public void setId(Long value) {
    this.id = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return id == null ? Map.of() : Map.of("self", "/api/domain/thirdPartyProvider/" + id);
  }

  public String getName() {
    return name;
  }

  public void setName(String value) {
    this.name = value;
  }

  public String getRegistrationId() {
    return registrationId;
  }

  public void setRegistrationId(String value) {
    this.registrationId = value;
  }

  public String getWebsite() {
    return website;
  }

  public void setWebsite(String value) {
    this.website = value;
  }
}
