package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;

@Entity
@Table(name = "hm_ExchangeRate")
@Access(AccessType.FIELD)
public class ExchangeRate {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JsonIgnore
  private Long id;

  @Column(name = "attr_baseCurrency", nullable = true)
  private String baseCurrency;

  @Column(name = "attr_counterCurrency", nullable = true)
  private String counterCurrency;

  @Column(name = "attr_rate", nullable = true)
  private BigDecimal rate;

  @Column(name = "attr_asOf", nullable = true)
  private LocalDate asOf;

  @Column(name = "attr_source", nullable = true)
  private String source;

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
      name = "rel_ExchangeRate_FxTrades",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<FXTrade> FxTrades = new ArrayList<>();

  public List<FXTrade> getFxTrades() {
    return FxTrades;
  }

  public ExchangeRate() {}

  @JsonIgnore
  public Long getId() {
    return id;
  }

  public void setId(Long value) {
    this.id = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return id == null ? Map.of() : Map.of("self", "/api/domain/exchangeRate/" + id);
  }

  public String getBaseCurrency() {
    return baseCurrency;
  }

  public void setBaseCurrency(String value) {
    this.baseCurrency = value;
  }

  public String getCounterCurrency() {
    return counterCurrency;
  }

  public void setCounterCurrency(String value) {
    this.counterCurrency = value;
  }

  public BigDecimal getRate() {
    return rate;
  }

  public void setRate(BigDecimal value) {
    this.rate = value;
  }

  public LocalDate getAsOf() {
    return asOf;
  }

  public void setAsOf(LocalDate value) {
    this.asOf = value;
  }

  public String getSource() {
    return source;
  }

  public void setSource(String value) {
    this.source = value;
  }
}
