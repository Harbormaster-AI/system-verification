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
@Table(name = "hm_ExternalAccount")
@Access(AccessType.FIELD)
public class ExternalAccount {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JsonIgnore
  private Long id;

  @Column(name = "attr_name", nullable = true)
  private String name;

  @Valid
  @Embedded
  @AttributeOverrides({
    @AttributeOverride(name = "value", column = @Column(name = "attr_iban_value", nullable = true))
  })
  private IBAN iban;

  @Valid
  @Embedded
  @AttributeOverrides({
    @AttributeOverride(
        name = "value",
        column = @Column(name = "attr_accountNumber_value", nullable = true))
  })
  private AccountNumber accountNumber;

  @Valid
  @Embedded
  @AttributeOverrides({
    @AttributeOverride(name = "value", column = @Column(name = "attr_bic_value", nullable = true))
  })
  private BIC bic;

  @Column(name = "attr_bankName", nullable = true)
  private String bankName;

  @Column(name = "attr_country", nullable = true)
  private String country;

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
      name = "rel_ExternalAccount_Transactions",
      joinColumns = @JoinColumn(name = "parent_id"),
      inverseJoinColumns = @JoinColumn(name = "target_id"))
  private List<Transaction> Transactions = new ArrayList<>();

  public List<Transaction> getTransactions() {
    return Transactions;
  }

  public ExternalAccount() {}

  @JsonIgnore
  public Long getId() {
    return id;
  }

  public void setId(Long value) {
    this.id = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return id == null ? Map.of() : Map.of("self", "/api/domain/externalAccount/" + id);
  }

  public String getName() {
    return name;
  }

  public void setName(String value) {
    this.name = value;
  }

  public IBAN getIban() {
    return iban;
  }

  public void setIban(IBAN value) {
    this.iban = value;
  }

  public AccountNumber getAccountNumber() {
    return accountNumber;
  }

  public void setAccountNumber(AccountNumber value) {
    this.accountNumber = value;
  }

  public BIC getBic() {
    return bic;
  }

  public void setBic(BIC value) {
    this.bic = value;
  }

  public String getBankName() {
    return bankName;
  }

  public void setBankName(String value) {
    this.bankName = value;
  }

  public String getCountry() {
    return country;
  }

  public void setCountry(String value) {
    this.country = value;
  }
}
