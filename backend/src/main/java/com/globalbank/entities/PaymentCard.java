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
@Table(name = "hm_PaymentCard")
@Access(AccessType.FIELD)
public class PaymentCard {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JsonIgnore
  private Long id;

  @Valid
  @Embedded
  @AttributeOverrides({
    @AttributeOverride(
        name = "value",
        column = @Column(name = "attr_cardNumber_value", nullable = true))
  })
  private CardPAN cardNumber;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_cardType", nullable = true)
  private CardType cardType;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_cardStatus", nullable = true)
  private CardStatus cardStatus;

  @Column(name = "attr_embossedName", nullable = true)
  private String embossedName;

  @Column(name = "attr_expiryMonth", nullable = true)
  private Integer expiryMonth;

  @Column(name = "attr_expiryYear", nullable = true)
  private Integer expiryYear;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_network", nullable = true)
  private CardNetwork network;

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
  @JoinColumn(name = "ref_Customer")
  private Customer Customer;

  public Customer getCustomer() {
    return Customer;
  }

  public void setCustomer(Customer value) {
    this.Customer = value;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_PaymentCard_Transactions",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<Transaction> Transactions = new ArrayList<>();

  public List<Transaction> getTransactions() {
    return Transactions;
  }

  public PaymentCard() {}

  @JsonIgnore
  public Long getId() {
    return id;
  }

  public void setId(Long value) {
    this.id = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return id == null ? Map.of() : Map.of("self", "/api/domain/paymentCard/" + id);
  }

  public CardPAN getCardNumber() {
    return cardNumber;
  }

  public void setCardNumber(CardPAN value) {
    this.cardNumber = value;
  }

  public CardType getCardType() {
    return cardType;
  }

  public void setCardType(CardType value) {
    this.cardType = value;
  }

  public CardStatus getCardStatus() {
    return cardStatus;
  }

  public void setCardStatus(CardStatus value) {
    this.cardStatus = value;
  }

  public String getEmbossedName() {
    return embossedName;
  }

  public void setEmbossedName(String value) {
    this.embossedName = value;
  }

  public Integer getExpiryMonth() {
    return expiryMonth;
  }

  public void setExpiryMonth(Integer value) {
    this.expiryMonth = value;
  }

  public Integer getExpiryYear() {
    return expiryYear;
  }

  public void setExpiryYear(Integer value) {
    this.expiryYear = value;
  }

  public CardNetwork getNetwork() {
    return network;
  }

  public void setNetwork(CardNetwork value) {
    this.network = value;
  }
}
