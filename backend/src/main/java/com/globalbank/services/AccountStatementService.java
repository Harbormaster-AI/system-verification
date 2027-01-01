package com.globalbank.services;

import com.globalbank.entities.AccountStatement;
import com.globalbank.exceptions.NotFoundException;
import com.globalbank.repositories.AccountStatementRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class AccountStatementService {
  private final AccountStatementRepository repository;

  public AccountStatementService(AccountStatementRepository repository) {
    this.repository = repository;
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public List<AccountStatement> findAll() {
    return repository.findAll();
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public AccountStatement findById(Long id) {
    return repository.findById(id).orElseThrow(() -> new NotFoundException("AccountStatement", id));
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public AccountStatement create(@Valid AccountStatement value) {
    return repository.save(value);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public AccountStatement replace(Long id, @Valid AccountStatement value) {
    AccountStatement existing = findById(id);
    existing.setStatementNumber(value.getStatementNumber());
    existing.setPeriodStart(value.getPeriodStart());
    existing.setPeriodEnd(value.getPeriodEnd());
    existing.setOpeningBalance(value.getOpeningBalance());
    existing.setClosingBalance(value.getClosingBalance());
    existing.setDeliveryMethod(value.getDeliveryMethod());
    return repository.save(existing);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public void delete(Long id) {
    if (!repository.existsById(id)) throw new NotFoundException("AccountStatement", id);
    repository.deleteById(id);
  }
}
