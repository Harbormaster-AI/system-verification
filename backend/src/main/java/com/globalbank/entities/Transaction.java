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
@Table(name = "hm_Transaction")
@Access(AccessType.FIELD)
public class Transaction {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JsonIgnore
  private Long id;

  @Column(name = "attr_bookingDate", nullable = true)
  private LocalDate bookingDate;

  @Column(name = "attr_valueDate", nullable = true)
  private LocalDate valueDate;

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
  @Column(name = "attr_direction", nullable = true)
  private TransactionDirection direction;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_transactionType", nullable = true)
  private TransactionType transactionType;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_status", nullable = true)
  private TransactionStatus status;

  @Column(name = "attr_description", nullable = true)
  private String description;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_channel", nullable = true)
  private ChannelType channel;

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
  @JoinColumn(name = "ref_ExternalCounterparty")
  private ExternalAccount ExternalCounterparty;

  public ExternalAccount getExternalCounterparty() {
    return ExternalCounterparty;
  }

  public void setExternalCounterparty(ExternalAccount value) {
    this.ExternalCounterparty = value;
  }

  @JsonIgnore
  @ManyToOne(optional = false)
  @JoinColumn(name = "ref_PaymentCard")
  private PaymentCard PaymentCard;

  public PaymentCard getPaymentCard() {
    return PaymentCard;
  }

  public void setPaymentCard(PaymentCard value) {
    this.PaymentCard = value;
  }

  @JsonIgnore
  @ManyToOne(optional = false)
  @JoinColumn(name = "ref_FundsTransfer")
  private FundsTransfer FundsTransfer;

  public FundsTransfer getFundsTransfer() {
    return FundsTransfer;
  }

  public void setFundsTransfer(FundsTransfer value) {
    this.FundsTransfer = value;
  }

  @JsonIgnore
  @ManyToOne(optional = false)
  @JoinColumn(name = "ref_FxTrade")
  private FXTrade FxTrade;

  public FXTrade getFxTrade() {
    return FxTrade;
  }

  public void setFxTrade(FXTrade value) {
    this.FxTrade = value;
  }

  @JsonIgnore
  @ManyToOne(optional = false)
  @JoinColumn(name = "ref_Dispute")
  private Dispute Dispute;

  public Dispute getDispute() {
    return Dispute;
  }

  public void setDispute(Dispute value) {
    this.Dispute = value;
  }

  public Transaction() {}

  @JsonIgnore
  public Long getId() {
    return id;
  }

  public void setId(Long value) {
    this.id = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return id == null ? Map.of() : Map.of("self", "/api/domain/transaction/" + id);
  }

  public LocalDate getBookingDate() {
    return bookingDate;
  }

  public void setBookingDate(LocalDate value) {
    this.bookingDate = value;
  }

  public LocalDate getValueDate() {
    return valueDate;
  }

  public void setValueDate(LocalDate value) {
    this.valueDate = value;
  }

  public Money getAmount() {
    return amount;
  }

  public void setAmount(Money value) {
    this.amount = value;
  }

  public TransactionDirection getDirection() {
    return direction;
  }

  public void setDirection(TransactionDirection value) {
    this.direction = value;
  }

  public TransactionType getTransactionType() {
    return transactionType;
  }

  public void setTransactionType(TransactionType value) {
    this.transactionType = value;
  }

  public TransactionStatus getStatus() {
    return status;
  }

  public void setStatus(TransactionStatus value) {
    this.status = value;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String value) {
    this.description = value;
  }

  public ChannelType getChannel() {
    return channel;
  }

  public void setChannel(ChannelType value) {
    this.channel = value;
  }
}
