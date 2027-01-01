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
@Table(name = "hm_FXTrade")
@Access(AccessType.FIELD)
public class FXTrade {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JsonIgnore
  private Long id;

  @Column(name = "attr_tradeReference", nullable = true)
  private String tradeReference;

  @Column(name = "attr_tradeDate", nullable = true)
  private LocalDate tradeDate;

  @Column(name = "attr_settlementDate", nullable = true)
  private LocalDate settlementDate;

  @Valid
  @Embedded
  @AttributeOverrides({
    @AttributeOverride(
        name = "amount",
        column = @Column(name = "attr_amountSold_amount", nullable = true)),
    @AttributeOverride(
        name = "currency",
        column = @Column(name = "attr_amountSold_currency", nullable = true))
  })
  private Money amountSold;

  @Valid
  @Embedded
  @AttributeOverrides({
    @AttributeOverride(
        name = "amount",
        column = @Column(name = "attr_amountBought_amount", nullable = true)),
    @AttributeOverride(
        name = "currency",
        column = @Column(name = "attr_amountBought_currency", nullable = true))
  })
  private Money amountBought;

  @Column(name = "attr_rate", nullable = true)
  private BigDecimal rate;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_status", nullable = true)
  private TradeStatus status;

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
  @JoinColumn(name = "ref_ExchangeRate")
  private ExchangeRate ExchangeRate;

  public ExchangeRate getExchangeRate() {
    return ExchangeRate;
  }

  public void setExchangeRate(ExchangeRate value) {
    this.ExchangeRate = value;
  }

  @JsonIgnore
  @ManyToOne(optional = false)
  @JoinColumn(name = "ref_SourceAccount")
  private Account SourceAccount;

  public Account getSourceAccount() {
    return SourceAccount;
  }

  public void setSourceAccount(Account value) {
    this.SourceAccount = value;
  }

  @JsonIgnore
  @ManyToOne(optional = false)
  @JoinColumn(name = "ref_DestinationAccount")
  private Account DestinationAccount;

  public Account getDestinationAccount() {
    return DestinationAccount;
  }

  public void setDestinationAccount(Account value) {
    this.DestinationAccount = value;
  }

  @JsonIgnore
  @ManyToOne(optional = false)
  @JoinColumn(name = "ref_Transaction")
  private Transaction Transaction;

  public Transaction getTransaction() {
    return Transaction;
  }

  public void setTransaction(Transaction value) {
    this.Transaction = value;
  }

  public FXTrade() {}

  @JsonIgnore
  public Long getId() {
    return id;
  }

  public void setId(Long value) {
    this.id = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return id == null ? Map.of() : Map.of("self", "/api/domain/fXTrade/" + id);
  }

  public String getTradeReference() {
    return tradeReference;
  }

  public void setTradeReference(String value) {
    this.tradeReference = value;
  }

  public LocalDate getTradeDate() {
    return tradeDate;
  }

  public void setTradeDate(LocalDate value) {
    this.tradeDate = value;
  }

  public LocalDate getSettlementDate() {
    return settlementDate;
  }

  public void setSettlementDate(LocalDate value) {
    this.settlementDate = value;
  }

  public Money getAmountSold() {
    return amountSold;
  }

  public void setAmountSold(Money value) {
    this.amountSold = value;
  }

  public Money getAmountBought() {
    return amountBought;
  }

  public void setAmountBought(Money value) {
    this.amountBought = value;
  }

  public BigDecimal getRate() {
    return rate;
  }

  public void setRate(BigDecimal value) {
    this.rate = value;
  }

  public TradeStatus getStatus() {
    return status;
  }

  public void setStatus(TradeStatus value) {
    this.status = value;
  }
}
