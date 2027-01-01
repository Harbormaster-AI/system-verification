package com.globalbank.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.UUID;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

@Node("IdentityDocument")
public class IdentityDocument {
  @Id
  @Property("graphId")
  @JsonIgnore
  private String graphId = UUID.randomUUID().toString();

  @org.springframework.data.neo4j.core.schema.Property("documentType")
  private String documentType;

  @org.springframework.data.neo4j.core.schema.Property("documentNumber")
  private String documentNumber;

  @org.springframework.data.neo4j.core.schema.Property("issuingCountry")
  private String issuingCountry;

  @org.springframework.data.neo4j.core.schema.Property("expirationDate")
  private java.time.LocalDate expirationDate;

  public IdentityDocument() {}

  public String getGraphId() {
    return graphId;
  }

  public void setGraphId(String value) {
    graphId = value;
  }

  @JsonProperty("_links")
  public Map<String, String> getLinks() {
    return graphId == null ? Map.of() : Map.of("self", "/graph/IdentityDocument/" + graphId);
  }

  public String getDocumentType() {
    return documentType;
  }

  public void setDocumentType(String value) {
    this.documentType = value;
  }

  public String getDocumentNumber() {
    return documentNumber;
  }

  public void setDocumentNumber(String value) {
    this.documentNumber = value;
  }

  public String getIssuingCountry() {
    return issuingCountry;
  }

  public void setIssuingCountry(String value) {
    this.issuingCountry = value;
  }

  public java.time.LocalDate getExpirationDate() {
    return expirationDate;
  }

  public void setExpirationDate(java.time.LocalDate value) {
    this.expirationDate = value;
  }
}
