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
@Table(name = "hm_StandingInstruction")
@Access(AccessType.FIELD)
public class StandingInstruction {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JsonIgnore
  private Long id;

  @Column(name = "attr_instructionId", nullable = true)
  private String instructionId;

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

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_frequency", nullable = true)
  private StandingInstructionFrequency frequency;

  @Column(name = "attr_nextExecutionDate", nullable = true)
  private LocalDate nextExecutionDate;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_status", nullable = true)
  private StandingInstructionStatus status;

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
  @JoinColumn(name = "ref_Beneficiary")
  private ExternalAccount Beneficiary;

  public ExternalAccount getBeneficiary() {
    return Beneficiary;
  }

  public void setBeneficiary(ExternalAccount value) {
    this.Beneficiary = value;
  }

  public StandingInstruction() {}

  @JsonIgnore
  public Long getId() {
    return id;
  }

  public void setId(Long value) {
    this.id = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return id == null ? Map.of() : Map.of("self", "/api/domain/standingInstruction/" + id);
  }

  public String getInstructionId() {
    return instructionId;
  }

  public void setInstructionId(String value) {
    this.instructionId = value;
  }

  public Money getAmount() {
    return amount;
  }

  public void setAmount(Money value) {
    this.amount = value;
  }

  public StandingInstructionFrequency getFrequency() {
    return frequency;
  }

  public void setFrequency(StandingInstructionFrequency value) {
    this.frequency = value;
  }

  public LocalDate getNextExecutionDate() {
    return nextExecutionDate;
  }

  public void setNextExecutionDate(LocalDate value) {
    this.nextExecutionDate = value;
  }

  public StandingInstructionStatus getStatus() {
    return status;
  }

  public void setStatus(StandingInstructionStatus value) {
    this.status = value;
  }
}
