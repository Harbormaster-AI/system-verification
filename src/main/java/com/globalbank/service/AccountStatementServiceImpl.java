package com.globalbank.service;

import com.globalbank.controller.AccountStatementRequest;
import com.globalbank.exception.ResourceNotFoundException;
import com.globalbank.model.AccountStatement;
import com.globalbank.repository.AccountStatementRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class AccountStatementServiceImpl implements AccountStatementService {
  private final AccountStatementRepository repository;

  public AccountStatementServiceImpl(AccountStatementRepository repository) {
    this.repository = repository;
  }

  @Override
  public AccountStatement create(AccountStatementRequest request) {
    request.validate(true);
    AccountStatement value = new AccountStatement();
    value.setId(UUID.randomUUID().toString());
    apply(value, request);
    return repository.save(value);
  }

  @Override
  public AccountStatement find(String id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
  }

  @Override
  public List<AccountStatement> findAll() {
    return repository.findAll();
  }

  @Override
  public AccountStatement update(String id, AccountStatementRequest request) {
    request.validate(false);
    AccountStatement value = find(id);
    apply(value, request);
    return repository.save(value);
  }

  private void apply(AccountStatement value, AccountStatementRequest request) {
    if (request.has("statementNumber")) value.setStatementNumber(request.getStatementNumber());
    if (request.has("periodStart")) value.setPeriodStart(request.getPeriodStart());
    if (request.has("periodEnd")) value.setPeriodEnd(request.getPeriodEnd());
    if (request.has("openingBalance")) value.setOpeningBalance(request.getOpeningBalance());
    if (request.has("closingBalance")) value.setClosingBalance(request.getClosingBalance());
    if (request.has("deliveryMethod")) value.setDeliveryMethod(request.getDeliveryMethod());
  }
}
