package com.globalbank.services;

import com.globalbank.entities.ExternalAccount;
import com.globalbank.exceptions.NotFoundException;
import com.globalbank.repositories.ExternalAccountRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class ExternalAccountService {
  private final ExternalAccountRepository repository;

  public ExternalAccountService(ExternalAccountRepository repository) {
    this.repository = repository;
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public List<ExternalAccount> findAll() {
    return repository.findAll();
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public ExternalAccount findById(Long id) {
    return repository.findById(id).orElseThrow(() -> new NotFoundException("ExternalAccount", id));
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public ExternalAccount create(@Valid ExternalAccount value) {
    return repository.save(value);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public ExternalAccount replace(Long id, @Valid ExternalAccount value) {
    ExternalAccount existing = findById(id);
    existing.setName(value.getName());
    existing.setIban(value.getIban());
    existing.setAccountNumber(value.getAccountNumber());
    existing.setBic(value.getBic());
    existing.setBankName(value.getBankName());
    existing.setCountry(value.getCountry());
    return repository.save(existing);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public void delete(Long id) {
    if (!repository.existsById(id)) throw new NotFoundException("ExternalAccount", id);
    repository.deleteById(id);
  }
}
