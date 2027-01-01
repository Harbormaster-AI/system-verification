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
@Table(name = "hm_LoanAccount")
@Access(AccessType.FIELD)
public class LoanAccount {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JsonIgnore
  private Long id;

  @Column(name = "attr_loanNumber", nullable = true)
  private String loanNumber;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_loanType", nullable = true)
  private LoanType loanType;

  @Valid
  @Embedded
  @AttributeOverrides({
    @AttributeOverride(
        name = "amount",
        column = @Column(name = "attr_principalAmount_amount", nullable = true)),
    @AttributeOverride(
        name = "currency",
        column = @Column(name = "attr_principalAmount_currency", nullable = true))
  })
  private Money principalAmount;

  @Valid
  @Embedded
  @AttributeOverrides({
    @AttributeOverride(
        name = "amount",
        column = @Column(name = "attr_outstandingPrincipal_amount", nullable = true)),
    @AttributeOverride(
        name = "currency",
        column = @Column(name = "attr_outstandingPrincipal_currency", nullable = true))
  })
  private Money outstandingPrincipal;

  @Valid
  @Embedded
  @AttributeOverrides({
    @AttributeOverride(
        name = "value",
        column = @Column(name = "attr_interestRate_value", nullable = true))
  })
  private Percentage interestRate;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_rateType", nullable = true)
  private RateType rateType;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_compounding", nullable = true)
  private InterestCompounding compounding;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_status", nullable = true)
  private LoanStatus status;

  @Column(name = "attr_originationDate", nullable = true)
  private LocalDate originationDate;

  @Column(name = "attr_maturityDate", nullable = true)
  private LocalDate maturityDate;

  @Column(name = "attr_paymentDayOfMonth", nullable = true)
  private Integer paymentDayOfMonth;

  @Column(name = "attr_currency", nullable = true)
  private String currency;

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
  @JoinColumn(name = "ref_Branch")
  private Branch Branch;

  public Branch getBranch() {
    return Branch;
  }

  public void setBranch(Branch value) {
    this.Branch = value;
  }

  @JsonIgnore
  @ManyToOne(optional = false)
  @JoinColumn(name = "ref_Product")
  private BankingProduct Product;

  public BankingProduct getProduct() {
    return Product;
  }

  public void setProduct(BankingProduct value) {
    this.Product = value;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_LoanAccount_Borrowers",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<Customer> Borrowers = new ArrayList<>();

  public List<Customer> getBorrowers() {
    return Borrowers;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_LoanAccount_RepaymentSchedule",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<RepaymentSchedule> RepaymentSchedule = new ArrayList<>();

  public List<RepaymentSchedule> getRepaymentSchedule() {
    return RepaymentSchedule;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_LoanAccount_Payments",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<LoanPayment> Payments = new ArrayList<>();

  public List<LoanPayment> getPayments() {
    return Payments;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_LoanAccount_Collateral",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<Collateral> Collateral = new ArrayList<>();

  public List<Collateral> getCollateral() {
    return Collateral;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_LoanAccount_FeeCharges",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<FeeCharge> FeeCharges = new ArrayList<>();

  public List<FeeCharge> getFeeCharges() {
    return FeeCharges;
  }

  public LoanAccount() {}

  @JsonIgnore
  public Long getId() {
    return id;
  }

  public void setId(Long value) {
    this.id = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return id == null ? Map.of() : Map.of("self", "/api/domain/loanAccount/" + id);
  }

  public String getLoanNumber() {
    return loanNumber;
  }

  public void setLoanNumber(String value) {
    this.loanNumber = value;
  }

  public LoanType getLoanType() {
    return loanType;
  }

  public void setLoanType(LoanType value) {
    this.loanType = value;
  }

  public Money getPrincipalAmount() {
    return principalAmount;
  }

  public void setPrincipalAmount(Money value) {
    this.principalAmount = value;
  }

  public Money getOutstandingPrincipal() {
    return outstandingPrincipal;
  }

  public void setOutstandingPrincipal(Money value) {
    this.outstandingPrincipal = value;
  }

  public Percentage getInterestRate() {
    return interestRate;
  }

  public void setInterestRate(Percentage value) {
    this.interestRate = value;
  }

  public RateType getRateType() {
    return rateType;
  }

  public void setRateType(RateType value) {
    this.rateType = value;
  }

  public InterestCompounding getCompounding() {
    return compounding;
  }

  public void setCompounding(InterestCompounding value) {
    this.compounding = value;
  }

  public LoanStatus getStatus() {
    return status;
  }

  public void setStatus(LoanStatus value) {
    this.status = value;
  }

  public LocalDate getOriginationDate() {
    return originationDate;
  }

  public void setOriginationDate(LocalDate value) {
    this.originationDate = value;
  }

  public LocalDate getMaturityDate() {
    return maturityDate;
  }

  public void setMaturityDate(LocalDate value) {
    this.maturityDate = value;
  }

  public Integer getPaymentDayOfMonth() {
    return paymentDayOfMonth;
  }

  public void setPaymentDayOfMonth(Integer value) {
    this.paymentDayOfMonth = value;
  }

  public String getCurrency() {
    return currency;
  }

  public void setCurrency(String value) {
    this.currency = value;
  }
}
