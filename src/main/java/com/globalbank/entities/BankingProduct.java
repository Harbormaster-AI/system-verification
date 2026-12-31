package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;

@Entity
@Table(name = "hm_BankingProduct")
@Access(AccessType.FIELD)
public class BankingProduct {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JsonIgnore
  private Long id;

  @Column(name = "attr_productCode", nullable = true)
  private String productCode;

  @Column(name = "attr_name", nullable = true)
  private String name;

  @Enumerated(EnumType.STRING)
  @Column(name = "attr_productCategory", nullable = true)
  private ProductCategory productCategory;

  @Column(name = "attr_description", nullable = true)
  private String description;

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
      name = "rel_BankingProduct_Accounts",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<Account> Accounts = new ArrayList<>();

  public List<Account> getAccounts() {
    return Accounts;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_BankingProduct_LoanAccounts",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<LoanAccount> LoanAccounts = new ArrayList<>();

  public List<LoanAccount> getLoanAccounts() {
    return LoanAccounts;
  }

  @JsonIgnore
  @OneToMany
  @JoinTable(
      name = "rel_BankingProduct_PaymentCards",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<PaymentCard> PaymentCards = new ArrayList<>();

  public List<PaymentCard> getPaymentCards() {
    return PaymentCards;
  }

  public BankingProduct() {}

  @JsonIgnore
  public Long getId() {
    return id;
  }

  public void setId(Long value) {
    this.id = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return id == null ? Map.of() : Map.of("self", "/api/domain/bankingProduct/" + id);
  }

  public String getProductCode() {
    return productCode;
  }

  public void setProductCode(String value) {
    this.productCode = value;
  }

  public String getName() {
    return name;
  }

  public void setName(String value) {
    this.name = value;
  }

  public ProductCategory getProductCategory() {
    return productCategory;
  }

  public void setProductCategory(ProductCategory value) {
    this.productCategory = value;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String value) {
    this.description = value;
  }
}
