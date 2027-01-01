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
@Table(name = "hm_AccountStatement")
@Access(AccessType.FIELD)
public class AccountStatement {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JsonIgnore
  private Long id;

  @Column(name = "attr_statementNumber", nullable = true)
  private String statementNumber;

  @Column(name = "attr_periodStart", nullable = true)
  private LocalDate periodStart;

  @Column(name = "attr_periodEnd", nullable = true)
  private LocalDate periodEnd;

  @Valid
  @Embedded
  @AttributeOverrides({
    @AttributeOverride(
        name = "amount",
        column = @Column(name = "attr_openingBalance_amount", nullable = true)),
    @AttributeOverride(
        name = "currency",
        column = @Column(name = "attr_openingBalance_currency", nullable = true))
  })
  private Money openingBalance;

  @Valid
  @Embedded
  @AttributeOverrides({
    @AttributeOverride(
        name = "amount",
        column = @Column(name = "attr_closingBalance_amount", nullable = true)),
    @AttributeOverride(
        name = "currency",
        column = @Column(name = "attr_closingBalance_currency", nullable = true))
  })
  private Money closingBalance;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_deliveryMethod", nullable = true)
  private StatementDeliveryMethod deliveryMethod;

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

  public AccountStatement() {}

  @JsonIgnore
  public Long getId() {
    return id;
  }

  public void setId(Long value) {
    this.id = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return id == null ? Map.of() : Map.of("self", "/api/domain/accountStatement/" + id);
  }

  public String getStatementNumber() {
    return statementNumber;
  }

  public void setStatementNumber(String value) {
    this.statementNumber = value;
  }

  public LocalDate getPeriodStart() {
    return periodStart;
  }

  public void setPeriodStart(LocalDate value) {
    this.periodStart = value;
  }

  public LocalDate getPeriodEnd() {
    return periodEnd;
  }

  public void setPeriodEnd(LocalDate value) {
    this.periodEnd = value;
  }

  public Money getOpeningBalance() {
    return openingBalance;
  }

  public void setOpeningBalance(Money value) {
    this.openingBalance = value;
  }

  public Money getClosingBalance() {
    return closingBalance;
  }

  public void setClosingBalance(Money value) {
    this.closingBalance = value;
  }

  public StatementDeliveryMethod getDeliveryMethod() {
    return deliveryMethod;
  }

  public void setDeliveryMethod(StatementDeliveryMethod value) {
    this.deliveryMethod = value;
  }
}
