package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.UUID;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

@Node("Bank")
public class Bank {
  @Id
  @Property("graphId")
  @JsonIgnore
  private String graphId = UUID.randomUUID().toString();

  @org.springframework.data.neo4j.core.schema.Property("name")
  private String name;

  @org.springframework.data.neo4j.core.schema.Property("legalName")
  private String legalName;

  @org.springframework.data.neo4j.core.schema.CompositeProperty(converter = BICConverter.class)
  private BIC swiftBic;

  @org.springframework.data.neo4j.core.schema.Property("headquartersCountry")
  private String headquartersCountry;

  @org.springframework.data.neo4j.core.schema.Property("website")
  private String website;

  public Bank() {}

  public String getGraphId() {
    return graphId;
  }

  public void setGraphId(String value) {
    graphId = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return graphId == null ? Map.of() : Map.of("self", "/graph/Bank/" + graphId);
  }

  public String getName() {
    return name;
  }

  public void setName(String value) {
    this.name = value;
  }

  public String getLegalName() {
    return legalName;
  }

  public void setLegalName(String value) {
    this.legalName = value;
  }

  public BIC getSwiftBic() {
    return swiftBic;
  }

  public void setSwiftBic(BIC value) {
    this.swiftBic = value;
  }

  public String getHeadquartersCountry() {
    return headquartersCountry;
  }

  public void setHeadquartersCountry(String value) {
    this.headquartersCountry = value;
  }

  public String getWebsite() {
    return website;
  }

  public void setWebsite(String value) {
    this.website = value;
  }
}
