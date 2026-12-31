package com.globalbank.controller;

import com.globalbank.model.*;
import java.math.*;
import java.time.*;
import java.util.*;

public record BankingProductResponse(
    String productCode, String name, ProductCategory productCategory, String description) {
  public static BankingProductResponse from(BankingProduct value) {
    return new BankingProductResponse(
        value.getProductCode(),
        value.getName(),
        value.getProductCategory(),
        value.getDescription());
  }
}
