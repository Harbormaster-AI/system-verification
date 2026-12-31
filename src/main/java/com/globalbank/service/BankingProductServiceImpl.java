package com.globalbank.service;

import com.globalbank.controller.BankingProductRequest;
import com.globalbank.exception.ResourceNotFoundException;
import com.globalbank.model.BankingProduct;
import com.globalbank.repository.BankingProductRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class BankingProductServiceImpl implements BankingProductService {
  private final BankingProductRepository repository;

  public BankingProductServiceImpl(BankingProductRepository repository) {
    this.repository = repository;
  }

  @Override
  public BankingProduct create(BankingProductRequest request) {
    request.validate(true);
    BankingProduct value = new BankingProduct();
    value.setId(UUID.randomUUID().toString());
    apply(value, request);
    return repository.save(value);
  }

  @Override
  public BankingProduct find(String id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
  }

  @Override
  public List<BankingProduct> findAll() {
    return repository.findAll();
  }

  @Override
  public BankingProduct update(String id, BankingProductRequest request) {
    request.validate(false);
    BankingProduct value = find(id);
    apply(value, request);
    return repository.save(value);
  }

  private void apply(BankingProduct value, BankingProductRequest request) {
    if (request.has("productCode")) value.setProductCode(request.getProductCode());
    if (request.has("name")) value.setName(request.getName());
    if (request.has("productCategory")) value.setProductCategory(request.getProductCategory());
    if (request.has("description")) value.setDescription(request.getDescription());
  }
}
