package com.globalbank.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "hm_AccountStatement")
public class AccountStatement {
  @Id @JsonIgnore private String id;

  private String statementNumber;
  private LocalDate periodStart;
  private LocalDate periodEnd;
  @Valid private Money openingBalance;
  @Valid private Money closingBalance;
  private StatementDeliveryMethod deliveryMethod;
  @JsonIgnore private String AccountId;

  public String getAccountId() {
    return AccountId;
  }

  public void setAccountId(String value) {
    this.AccountId = value;
  }

  public AccountStatement() {}

  public String getId() {
    return id;
  }

  public void setId(String value) {
    this.id = value;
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
