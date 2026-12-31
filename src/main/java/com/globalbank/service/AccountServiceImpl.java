package com.globalbank.service;

import com.globalbank.controller.AccountRequest;
import com.globalbank.exception.ResourceNotFoundException;
import com.globalbank.model.Account;
import com.globalbank.repository.AccountRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class AccountServiceImpl implements AccountService {
  private final AccountRepository repository;

  public AccountServiceImpl(AccountRepository repository) {
    this.repository = repository;
  }

  @Override
  public Account create(AccountRequest request) {
    request.validate(true);
    Account value = new Account();
    value.setId(UUID.randomUUID().toString());
    apply(value, request);
    return repository.save(value);
  }

  @Override
  public Account find(String id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
  }

  @Override
  public List<Account> findAll() {
    return repository.findAll();
  }

  @Override
  public Account update(String id, AccountRequest request) {
    request.validate(false);
    Account value = find(id);
    apply(value, request);
    return repository.save(value);
  }

  private void apply(Account value, AccountRequest request) {
    if (request.has("accountNumber")) value.setAccountNumber(request.getAccountNumber());
    if (request.has("iban")) value.setIban(request.getIban());
    if (request.has("accountName")) value.setAccountName(request.getAccountName());
    if (request.has("accountType")) value.setAccountType(request.getAccountType());
    if (request.has("ownershipType")) value.setOwnershipType(request.getOwnershipType());
    if (request.has("currency")) value.setCurrency(request.getCurrency());
    if (request.has("status")) value.setStatus(request.getStatus());
    if (request.has("openedOn")) value.setOpenedOn(request.getOpenedOn());
    if (request.has("closedOn")) value.setClosedOn(request.getClosedOn());
  }
}
