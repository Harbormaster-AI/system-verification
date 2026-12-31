package com.globalbank.service;

import com.globalbank.controller.BankingProductRequest;
import com.globalbank.model.BankingProduct;
import java.util.List;

public interface BankingProductService {
  BankingProduct create(BankingProductRequest request);

  BankingProduct find(String id);

  List<BankingProduct> findAll();

  BankingProduct update(String id, BankingProductRequest request);
}
