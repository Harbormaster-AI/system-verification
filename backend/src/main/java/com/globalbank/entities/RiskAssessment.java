package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;

@Entity
@Table(name = "hm_RiskAssessment")
@Access(AccessType.FIELD)
public class RiskAssessment {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JsonIgnore
  private Long id;

  @Column(name = "attr_score", nullable = true)
  private Integer score;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_rating", nullable = true)
  private RiskRating rating;

  @Column(name = "attr_assessedOn", nullable = true)
  private LocalDate assessedOn;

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

  public RiskAssessment() {}

  @JsonIgnore
  public Long getId() {
    return id;
  }

  public void setId(Long value) {
    this.id = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return id == null ? Map.of() : Map.of("self", "/api/domain/riskAssessment/" + id);
  }

  public Integer getScore() {
    return score;
  }

  public void setScore(Integer value) {
    this.score = value;
  }

  public RiskRating getRating() {
    return rating;
  }

  public void setRating(RiskRating value) {
    this.rating = value;
  }

  public LocalDate getAssessedOn() {
    return assessedOn;
  }

  public void setAssessedOn(LocalDate value) {
    this.assessedOn = value;
  }
}
