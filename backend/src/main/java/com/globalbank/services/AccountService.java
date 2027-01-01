package com.globalbank.services;

import com.globalbank.entities.Account;
import com.globalbank.exceptions.NotFoundException;
import com.globalbank.repositories.AccountRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class AccountService {
  private final AccountRepository repository;

  public AccountService(AccountRepository repository) {
    this.repository = repository;
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public List<Account> findAll() {
    return repository.findAll();
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public Account findById(Long id) {
    return repository.findById(id).orElseThrow(() -> new NotFoundException("Account", id));
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public Account create(@Valid Account value) {
    return repository.save(value);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public Account replace(Long id, @Valid Account value) {
    Account existing = findById(id);
    existing.setAccountNumber(value.getAccountNumber());
    existing.setIban(value.getIban());
    existing.setAccountName(value.getAccountName());
    existing.setAccountType(value.getAccountType());
    existing.setOwnershipType(value.getOwnershipType());
    existing.setCurrency(value.getCurrency());
    existing.setStatus(value.getStatus());
    existing.setOpenedOn(value.getOpenedOn());
    existing.setClosedOn(value.getClosedOn());
    return repository.save(existing);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public void delete(Long id) {
    if (!repository.existsById(id)) throw new NotFoundException("Account", id);
    repository.deleteById(id);
  }
}
