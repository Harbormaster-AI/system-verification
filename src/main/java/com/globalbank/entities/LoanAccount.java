package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.UUID;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

@Node("LoanAccount")
public class LoanAccount {
  @Id
  @Property("graphId")
  @JsonIgnore
  private String graphId = UUID.randomUUID().toString();

  @org.springframework.data.neo4j.core.schema.Property("loanNumber")
  private String loanNumber;

  @org.springframework.data.neo4j.core.schema.Property("loanType")
  private String loanType;

  @org.springframework.data.neo4j.core.schema.CompositeProperty(converter = MoneyConverter.class)
  private Money principalAmount;

  @org.springframework.data.neo4j.core.schema.CompositeProperty(converter = MoneyConverter.class)
  private Money outstandingPrincipal;

  @org.springframework.data.neo4j.core.schema.CompositeProperty(
      converter = PercentageConverter.class)
  private Percentage interestRate;

  @org.springframework.data.neo4j.core.schema.Property("rateType")
  private String rateType;

  @org.springframework.data.neo4j.core.schema.Property("compounding")
  private String compounding;

  @org.springframework.data.neo4j.core.schema.Property("status")
  private String status;

  @org.springframework.data.neo4j.core.schema.Property("originationDate")
  private java.time.LocalDate originationDate;

  @org.springframework.data.neo4j.core.schema.Property("maturityDate")
  private java.time.LocalDate maturityDate;

  @org.springframework.data.neo4j.core.schema.Property("paymentDayOfMonth")
  private Integer paymentDayOfMonth;

  @org.springframework.data.neo4j.core.schema.Property("currency")
  private String currency;

  public LoanAccount() {}

  public String getGraphId() {
    return graphId;
  }

  public void setGraphId(String value) {
    graphId = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return graphId == null ? Map.of() : Map.of("self", "/graph/LoanAccount/" + graphId);
  }

  public String getLoanNumber() {
    return loanNumber;
  }

  public void setLoanNumber(String value) {
    this.loanNumber = value;
  }

  public String getLoanType() {
    return loanType;
  }

  public void setLoanType(String value) {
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

  public String getRateType() {
    return rateType;
  }

  public void setRateType(String value) {
    this.rateType = value;
  }

  public String getCompounding() {
    return compounding;
  }

  public void setCompounding(String value) {
    this.compounding = value;
  }

  public String getStatus() {
    return status;
  }

  public void setStatus(String value) {
    this.status = value;
  }

  public java.time.LocalDate getOriginationDate() {
    return originationDate;
  }

  public void setOriginationDate(java.time.LocalDate value) {
    this.originationDate = value;
  }

  public java.time.LocalDate getMaturityDate() {
    return maturityDate;
  }

  public void setMaturityDate(java.time.LocalDate value) {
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
