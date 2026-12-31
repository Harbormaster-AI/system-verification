package com.globalbank.controller;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.globalbank.model.*;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;

@JsonIgnoreProperties(ignoreUnknown = false)
public class BankingProductRequest {
  private final Set<String> present = new HashSet<>();

  private String productCode;

  @JsonSetter("productCode")
  public void setProductCode(String value) {
    this.productCode = value;
    present.add("productCode");
  }

  public String getProductCode() {
    return productCode;
  }

  private String name;

  @JsonSetter("name")
  public void setName(String value) {
    this.name = value;
    present.add("name");
  }

  public String getName() {
    return name;
  }

  private ProductCategory productCategory;

  @JsonSetter("productCategory")
  public void setProductCategory(ProductCategory value) {
    this.productCategory = value;
    present.add("productCategory");
  }

  public ProductCategory getProductCategory() {
    return productCategory;
  }

  private String description;

  @JsonSetter("description")
  public void setDescription(String value) {
    this.description = value;
    present.add("description");
  }

  public String getDescription() {
    return description;
  }

  public boolean has(String field) {
    return present.contains(field);
  }

  public void validate(boolean create) {
    if (create) {
      if (!present.contains("productCode"))
        throw new IllegalArgumentException("productCode is required");
      if (!present.contains("name")) throw new IllegalArgumentException("name is required");
      if (!present.contains("productCategory"))
        throw new IllegalArgumentException("productCategory is required");
      if (!present.contains("description"))
        throw new IllegalArgumentException("description is required");
    }
  }
}
