package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.UUID;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

@Node("ExternalAccount")
public class ExternalAccount {
  @Id
  @Property("graphId")
  @JsonIgnore
  private String graphId = UUID.randomUUID().toString();

  @org.springframework.data.neo4j.core.schema.Property("name")
  private String name;

  @org.springframework.data.neo4j.core.schema.CompositeProperty(converter = IBANConverter.class)
  private IBAN iban;

  @org.springframework.data.neo4j.core.schema.CompositeProperty(
      converter = AccountNumberConverter.class)
  private AccountNumber accountNumber;

  @org.springframework.data.neo4j.core.schema.CompositeProperty(converter = BICConverter.class)
  private BIC bic;

  @org.springframework.data.neo4j.core.schema.Property("bankName")
  private String bankName;

  @org.springframework.data.neo4j.core.schema.Property("country")
  private String country;

  public ExternalAccount() {}

  public String getGraphId() {
    return graphId;
  }

  public void setGraphId(String value) {
    graphId = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return graphId == null ? Map.of() : Map.of("self", "/graph/ExternalAccount/" + graphId);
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
