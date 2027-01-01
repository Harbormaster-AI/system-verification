package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.UUID;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

@Node("ThirdPartyProvider")
public class ThirdPartyProvider {
  @Id
  @Property("graphId")
  @JsonIgnore
  private String graphId = UUID.randomUUID().toString();

  @org.springframework.data.neo4j.core.schema.Property("name")
  private String name;

  @org.springframework.data.neo4j.core.schema.Property("registrationId")
  private String registrationId;

  @org.springframework.data.neo4j.core.schema.Property("website")
  private String website;

  public ThirdPartyProvider() {}

  public String getGraphId() {
    return graphId;
  }

  public void setGraphId(String value) {
    graphId = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return graphId == null ? Map.of() : Map.of("self", "/graph/ThirdPartyProvider/" + graphId);
  }

  public String getName() {
    return name;
  }

  public void setName(String value) {
    this.name = value;
  }

  public String getRegistrationId() {
    return registrationId;
  }

  public void setRegistrationId(String value) {
    this.registrationId = value;
  }

  public String getWebsite() {
    return website;
  }

  public void setWebsite(String value) {
    this.website = value;
  }
}
