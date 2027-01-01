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
@Table(name = "hm_RepaymentSchedule")
@Access(AccessType.FIELD)
public class RepaymentSchedule {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JsonIgnore
  private Long id;

  @Column(name = "attr_installmentNumber", nullable = true)
  private Integer installmentNumber;

  @Column(name = "attr_dueDate", nullable = true)
  private LocalDate dueDate;

  @Valid
  @Embedded
  @AttributeOverrides({
    @AttributeOverride(
        name = "amount",
        column = @Column(name = "attr_principalDue_amount", nullable = true)),
    @AttributeOverride(
        name = "currency",
        column = @Column(name = "attr_principalDue_currency", nullable = true))
  })
  private Money principalDue;

  @Valid
  @Embedded
  @AttributeOverrides({
    @AttributeOverride(
        name = "amount",
        column = @Column(name = "attr_interestDue_amount", nullable = true)),
    @AttributeOverride(
        name = "currency",
        column = @Column(name = "attr_interestDue_currency", nullable = true))
  })
  private Money interestDue;

  @Valid
  @Embedded
  @AttributeOverrides({
    @AttributeOverride(
        name = "amount",
        column = @Column(name = "attr_totalDue_amount", nullable = true)),
    @AttributeOverride(
        name = "currency",
        column = @Column(name = "attr_totalDue_currency", nullable = true))
  })
  private Money totalDue;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_status", nullable = true)
  private InstallmentStatus status;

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

  @JsonIgnore
  @ManyToOne(optional = false)
  @JoinColumn(name = "ref_Payment")
  private LoanPayment Payment;

  public LoanPayment getPayment() {
    return Payment;
  }

  public void setPayment(LoanPayment value) {
    this.Payment = value;
  }

  public RepaymentSchedule() {}

  @JsonIgnore
  public Long getId() {
    return id;
  }

  public void setId(Long value) {
    this.id = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return id == null ? Map.of() : Map.of("self", "/api/domain/repaymentSchedule/" + id);
  }

  public Integer getInstallmentNumber() {
    return installmentNumber;
  }

  public void setInstallmentNumber(Integer value) {
    this.installmentNumber = value;
  }

  public LocalDate getDueDate() {
    return dueDate;
  }

  public void setDueDate(LocalDate value) {
    this.dueDate = value;
  }

  public Money getPrincipalDue() {
    return principalDue;
  }

  public void setPrincipalDue(Money value) {
    this.principalDue = value;
  }

  public Money getInterestDue() {
    return interestDue;
  }

  public void setInterestDue(Money value) {
    this.interestDue = value;
  }

  public Money getTotalDue() {
    return totalDue;
  }

  public void setTotalDue(Money value) {
    this.totalDue = value;
  }

  public InstallmentStatus getStatus() {
    return status;
  }

  public void setStatus(InstallmentStatus value) {
    this.status = value;
  }
}
