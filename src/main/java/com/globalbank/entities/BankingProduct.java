package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.UUID;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

@Node("BankingProduct")
public class BankingProduct {
  @Id
  @Property("graphId")
  @JsonIgnore
  private String graphId = UUID.randomUUID().toString();

  @org.springframework.data.neo4j.core.schema.Property("productCode")
  private String productCode;

  @org.springframework.data.neo4j.core.schema.Property("name")
  private String name;

  @org.springframework.data.neo4j.core.schema.Property("productCategory")
  private String productCategory;

  @org.springframework.data.neo4j.core.schema.Property("description")
  private String description;

  public BankingProduct() {}

  public String getGraphId() {
    return graphId;
  }

  public void setGraphId(String value) {
    graphId = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return graphId == null ? Map.of() : Map.of("self", "/graph/BankingProduct/" + graphId);
  }

  public String getProductCode() {
    return productCode;
  }

  public void setProductCode(String value) {
    this.productCode = value;
  }

  public String getName() {
    return name;
  }

  public void setName(String value) {
    this.name = value;
  }

  public String getProductCategory() {
    return productCategory;
  }

  public void setProductCategory(String value) {
    this.productCategory = value;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String value) {
    this.description = value;
  }
}
