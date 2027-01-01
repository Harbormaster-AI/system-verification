package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.UUID;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

@Node("RepaymentSchedule")
public class RepaymentSchedule {
  @Id
  @Property("graphId")
  @JsonIgnore
  private String graphId = UUID.randomUUID().toString();

  @org.springframework.data.neo4j.core.schema.Property("installmentNumber")
  private Integer installmentNumber;

  @org.springframework.data.neo4j.core.schema.Property("dueDate")
  private java.time.LocalDate dueDate;

  @org.springframework.data.neo4j.core.schema.CompositeProperty(converter = MoneyConverter.class)
  private Money principalDue;

  @org.springframework.data.neo4j.core.schema.CompositeProperty(converter = MoneyConverter.class)
  private Money interestDue;

  @org.springframework.data.neo4j.core.schema.CompositeProperty(converter = MoneyConverter.class)
  private Money totalDue;

  @org.springframework.data.neo4j.core.schema.Property("status")
  private String status;

  public RepaymentSchedule() {}

  public String getGraphId() {
    return graphId;
  }

  public void setGraphId(String value) {
    graphId = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return graphId == null ? Map.of() : Map.of("self", "/graph/RepaymentSchedule/" + graphId);
  }

  public Integer getInstallmentNumber() {
    return installmentNumber;
  }

  public void setInstallmentNumber(Integer value) {
    this.installmentNumber = value;
  }

  public java.time.LocalDate getDueDate() {
    return dueDate;
  }

  public void setDueDate(java.time.LocalDate value) {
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

  public String getStatus() {
    return status;
  }

  public void setStatus(String value) {
    this.status = value;
  }
}
