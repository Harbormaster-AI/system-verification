package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.UUID;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

@Node("Branch")
public class Branch {
  @Id
  @Property("graphId")
  @JsonIgnore
  private String graphId = UUID.randomUUID().toString();

  @org.springframework.data.neo4j.core.schema.Property("name")
  private String name;

  @org.springframework.data.neo4j.core.schema.Property("branchCode")
  private String branchCode;

  @org.springframework.data.neo4j.core.schema.CompositeProperty(converter = AddressConverter.class)
  private Address address;

  @org.springframework.data.neo4j.core.schema.Property("phone")
  private String phone;

  @org.springframework.data.neo4j.core.schema.Property("openingHours")
  private String openingHours;

  public Branch() {}

  public String getGraphId() {
    return graphId;
  }

  public void setGraphId(String value) {
    graphId = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return graphId == null ? Map.of() : Map.of("self", "/graph/Branch/" + graphId);
  }

  public String getName() {
    return name;
  }

  public void setName(String value) {
    this.name = value;
  }

  public String getBranchCode() {
    return branchCode;
  }

  public void setBranchCode(String value) {
    this.branchCode = value;
  }

  public Address getAddress() {
    return address;
  }

  public void setAddress(Address value) {
    this.address = value;
  }

  public String getPhone() {
    return phone;
  }

  public void setPhone(String value) {
    this.phone = value;
  }

  public String getOpeningHours() {
    return openingHours;
  }

  public void setOpeningHours(String value) {
    this.openingHours = value;
  }
}
