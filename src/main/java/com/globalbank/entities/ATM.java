package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.UUID;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

@Node("ATM")
public class ATM {
  @Id
  @Property("graphId")
  @JsonIgnore
  private String graphId = UUID.randomUUID().toString();

  @org.springframework.data.neo4j.core.schema.Property("terminalId")
  private String terminalId;

  @org.springframework.data.neo4j.core.schema.CompositeProperty(converter = AddressConverter.class)
  private Address location;

  @org.springframework.data.neo4j.core.schema.Property("status")
  private String status;

  public ATM() {}

  public String getGraphId() {
    return graphId;
  }

  public void setGraphId(String value) {
    graphId = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return graphId == null ? Map.of() : Map.of("self", "/graph/ATM/" + graphId);
  }

  public String getTerminalId() {
    return terminalId;
  }

  public void setTerminalId(String value) {
    this.terminalId = value;
  }

  public Address getLocation() {
    return location;
  }

  public void setLocation(Address value) {
    this.location = value;
  }

  public String getStatus() {
    return status;
  }

  public void setStatus(String value) {
    this.status = value;
  }
}
