package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;

@Entity
@Table(name = "hm_Consent")
@Access(AccessType.FIELD)
public class Consent {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JsonIgnore
  private Long id;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_consentType", nullable = true)
  private ConsentType consentType;

  @Column(name = "attr_grantedOn", nullable = true)
  private LocalDate grantedOn;

  @Column(name = "attr_expiresOn", nullable = true)
  private LocalDate expiresOn;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_status", nullable = true)
  private ConsentStatus status;

  @JsonIgnore
  @ManyToOne(optional = false)
  @JoinColumn(name = "ref_Customer")
  private Customer Customer;

  public Customer getCustomer() {
    return Customer;
  }

  public void setCustomer(Customer value) {
    this.Customer = value;
  }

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
  @ManyToOne(optional = false)
  @JoinColumn(name = "ref_ThirdPartyProvider")
  private ThirdPartyProvider ThirdPartyProvider;

  public ThirdPartyProvider getThirdPartyProvider() {
    return ThirdPartyProvider;
  }

  public void setThirdPartyProvider(ThirdPartyProvider value) {
    this.ThirdPartyProvider = value;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_Consent_AuthorizedAccounts",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<Account> AuthorizedAccounts = new ArrayList<>();

  public List<Account> getAuthorizedAccounts() {
    return AuthorizedAccounts;
  }

  public Consent() {}

  @JsonIgnore
  public Long getId() {
    return id;
  }

  public void setId(Long value) {
    this.id = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return id == null ? Map.of() : Map.of("self", "/api/domain/consent/" + id);
  }

  public ConsentType getConsentType() {
    return consentType;
  }

  public void setConsentType(ConsentType value) {
    this.consentType = value;
  }

  public LocalDate getGrantedOn() {
    return grantedOn;
  }

  public void setGrantedOn(LocalDate value) {
    this.grantedOn = value;
  }

  public LocalDate getExpiresOn() {
    return expiresOn;
  }

  public void setExpiresOn(LocalDate value) {
    this.expiresOn = value;
  }

  public ConsentStatus getStatus() {
    return status;
  }

  public void setStatus(ConsentStatus value) {
    this.status = value;
  }
}
