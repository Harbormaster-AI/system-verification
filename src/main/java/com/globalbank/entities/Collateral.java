package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.UUID;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

@Node("Collateral")
public class Collateral {
  @Id
  @Property("graphId")
  @JsonIgnore
  private String graphId = UUID.randomUUID().toString();

  @org.springframework.data.neo4j.core.schema.Property("collateralIdentifier")
  private String collateralIdentifier;

  @org.springframework.data.neo4j.core.schema.Property("collateralType")
  private String collateralType;

  @org.springframework.data.neo4j.core.schema.CompositeProperty(converter = MoneyConverter.class)
  private Money appraisedValue;

  @org.springframework.data.neo4j.core.schema.Property("description")
  private String description;

  @org.springframework.data.neo4j.core.schema.CompositeProperty(converter = AddressConverter.class)
  private Address location;

  public Collateral() {}

  public String getGraphId() {
    return graphId;
  }

  public void setGraphId(String value) {
    graphId = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return graphId == null ? Map.of() : Map.of("self", "/graph/Collateral/" + graphId);
  }

  public String getCollateralIdentifier() {
    return collateralIdentifier;
  }

  public void setCollateralIdentifier(String value) {
    this.collateralIdentifier = value;
  }

  public String getCollateralType() {
    return collateralType;
  }

  public void setCollateralType(String value) {
    this.collateralType = value;
  }

  public Money getAppraisedValue() {
    return appraisedValue;
  }

  public void setAppraisedValue(Money value) {
    this.appraisedValue = value;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String value) {
    this.description = value;
  }

  public Address getLocation() {
    return location;
  }

  public void setLocation(Address value) {
    this.location = value;
  }
}
