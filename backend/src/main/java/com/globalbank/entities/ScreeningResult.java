package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;

@Entity
@Table(name = "hm_ScreeningResult")
@Access(AccessType.FIELD)
public class ScreeningResult {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JsonIgnore
  private Long id;

  @Column(name = "attr_screeningDate", nullable = true)
  private LocalDate screeningDate;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_outcome", nullable = true)
  private ScreeningOutcome outcome;

  @Column(name = "attr_provider", nullable = true)
  private String provider;

  @JsonIgnore
  @ManyToOne(optional = false)
  @JoinColumn(name = "ref_KycProfile")
  private KycProfile KycProfile;

  public KycProfile getKycProfile() {
    return KycProfile;
  }

  public void setKycProfile(KycProfile value) {
    this.KycProfile = value;
  }

  public ScreeningResult() {}

  @JsonIgnore
  public Long getId() {
    return id;
  }

  public void setId(Long value) {
    this.id = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return id == null ? Map.of() : Map.of("self", "/api/domain/screeningResult/" + id);
  }

  public LocalDate getScreeningDate() {
    return screeningDate;
  }

  public void setScreeningDate(LocalDate value) {
    this.screeningDate = value;
  }

  public ScreeningOutcome getOutcome() {
    return outcome;
  }

  public void setOutcome(ScreeningOutcome value) {
    this.outcome = value;
  }

  public String getProvider() {
    return provider;
  }

  public void setProvider(String value) {
    this.provider = value;
  }
}
