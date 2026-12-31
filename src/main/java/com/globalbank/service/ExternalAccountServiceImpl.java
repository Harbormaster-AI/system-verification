package com.globalbank.service;

import com.globalbank.controller.ExternalAccountRequest;
import com.globalbank.exception.ResourceNotFoundException;
import com.globalbank.model.ExternalAccount;
import com.globalbank.repository.ExternalAccountRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class ExternalAccountServiceImpl implements ExternalAccountService {
  private final ExternalAccountRepository repository;

  public ExternalAccountServiceImpl(ExternalAccountRepository repository) {
    this.repository = repository;
  }

  @Override
  public ExternalAccount create(ExternalAccountRequest request) {
    request.validate(true);
    ExternalAccount value = new ExternalAccount();
    value.setId(UUID.randomUUID().toString());
    apply(value, request);
    return repository.save(value);
  }

  @Override
  public ExternalAccount find(String id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
  }

  @Override
  public List<ExternalAccount> findAll() {
    return repository.findAll();
  }

  @Override
  public ExternalAccount update(String id, ExternalAccountRequest request) {
    request.validate(false);
    ExternalAccount value = find(id);
    apply(value, request);
    return repository.save(value);
  }

  private void apply(ExternalAccount value, ExternalAccountRequest request) {
    if (request.has("name")) value.setName(request.getName());
    if (request.has("iban")) value.setIban(request.getIban());
    if (request.has("accountNumber")) value.setAccountNumber(request.getAccountNumber());
    if (request.has("bic")) value.setBic(request.getBic());
    if (request.has("bankName")) value.setBankName(request.getBankName());
    if (request.has("country")) value.setCountry(request.getCountry());
  }
}
