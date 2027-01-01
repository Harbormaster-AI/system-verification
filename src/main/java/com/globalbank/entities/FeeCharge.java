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
@Table(name = "hm_FeeCharge")
@Access(AccessType.FIELD)
public class FeeCharge {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JsonIgnore
  private Long id;

  @Column(name = "attr_feeCode", nullable = true)
  private String feeCode;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_feeType", nullable = true)
  private FeeType feeType;

  @Valid
  @Embedded
  @AttributeOverrides({
    @AttributeOverride(
        name = "amount",
        column = @Column(name = "attr_amount_amount", nullable = true)),
    @AttributeOverride(
        name = "currency",
        column = @Column(name = "attr_amount_currency", nullable = true))
  })
  private Money amount;

  @Column(name = "attr_appliedOn", nullable = true)
  private LocalDate appliedOn;

  @JsonIgnore
  @ManyToOne(optional = false)
  @JoinColumn(name = "ref_Account")
  private Account Account;

  public Account getAccount() {
    return Account;
  }

  public void setAccount(Account value) {
    this.Account = value;
  }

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

  public FeeCharge() {}

  @JsonIgnore
  public Long getId() {
    return id;
  }

  public void setId(Long value) {
    this.id = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return id == null ? Map.of() : Map.of("self", "/api/domain/feeCharge/" + id);
  }

  public String getFeeCode() {
    return feeCode;
  }

  public void setFeeCode(String value) {
    this.feeCode = value;
  }

  public FeeType getFeeType() {
    return feeType;
  }

  public void setFeeType(FeeType value) {
    this.feeType = value;
  }

  public Money getAmount() {
    return amount;
  }

  public void setAmount(Money value) {
    this.amount = value;
  }

  public LocalDate getAppliedOn() {
    return appliedOn;
  }

  public void setAppliedOn(LocalDate value) {
    this.appliedOn = value;
  }
}
