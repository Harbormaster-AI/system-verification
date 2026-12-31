package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;

@Entity
@Table(name = "hm_KycProfile")
@Access(AccessType.FIELD)
public class KycProfile {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JsonIgnore
  private Long id;

  @Column(name = "attr_profileId", nullable = true)
  private String profileId;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_status", nullable = true)
  private KycStatus status;

  @Column(name = "attr_lastReviewedOn", nullable = true)
  private LocalDate lastReviewedOn;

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
  @OneToMany
  @JoinTable(
      name = "rel_KycProfile_IdentityDocuments",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<IdentityDocument> IdentityDocuments = new ArrayList<>();

  public List<IdentityDocument> getIdentityDocuments() {
    return IdentityDocuments;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_KycProfile_RiskAssessments",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<RiskAssessment> RiskAssessments = new ArrayList<>();

  public List<RiskAssessment> getRiskAssessments() {
    return RiskAssessments;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_KycProfile_Screenings",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<ScreeningResult> Screenings = new ArrayList<>();

  public List<ScreeningResult> getScreenings() {
    return Screenings;
  }

  public KycProfile() {}

  @JsonIgnore
  public Long getId() {
    return id;
  }

  public void setId(Long value) {
    this.id = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return id == null ? Map.of() : Map.of("self", "/api/domain/kycProfile/" + id);
  }

  public String getProfileId() {
    return profileId;
  }

  public void setProfileId(String value) {
    this.profileId = value;
  }

  public KycStatus getStatus() {
    return status;
  }

  public void setStatus(KycStatus value) {
    this.status = value;
  }

  public LocalDate getLastReviewedOn() {
    return lastReviewedOn;
  }

  public void setLastReviewedOn(LocalDate value) {
    this.lastReviewedOn = value;
  }
}
