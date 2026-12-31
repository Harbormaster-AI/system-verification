package com.globalbank.service;

import com.globalbank.controller.BankRequest;
import com.globalbank.exception.ResourceNotFoundException;
import com.globalbank.model.Bank;
import com.globalbank.repository.BankRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class BankServiceImpl implements BankService {
  private final BankRepository repository;

  public BankServiceImpl(BankRepository repository) {
    this.repository = repository;
  }

  @Override
  public Bank create(BankRequest request) {
    request.validate(true);
    Bank value = new Bank();
    value.setId(UUID.randomUUID().toString());
    apply(value, request);
    return repository.save(value);
  }

  @Override
  public Bank find(String id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
  }

  @Override
  public List<Bank> findAll() {
    return repository.findAll();
  }

  @Override
  public Bank update(String id, BankRequest request) {
    request.validate(false);
    Bank value = find(id);
    apply(value, request);
    return repository.save(value);
  }

  private void apply(Bank value, BankRequest request) {
    if (request.has("name")) value.setName(request.getName());
    if (request.has("legalName")) value.setLegalName(request.getLegalName());
    if (request.has("swiftBic")) value.setSwiftBic(request.getSwiftBic());
    if (request.has("headquartersCountry"))
      value.setHeadquartersCountry(request.getHeadquartersCountry());
    if (request.has("website")) value.setWebsite(request.getWebsite());
  }
}
