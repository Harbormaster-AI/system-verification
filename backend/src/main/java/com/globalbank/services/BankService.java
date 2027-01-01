package com.globalbank.services;

import com.globalbank.entities.Bank;
import com.globalbank.exceptions.NotFoundException;
import com.globalbank.repositories.BankRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class BankService {
  private final BankRepository repository;

  public BankService(BankRepository repository) {
    this.repository = repository;
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public List<Bank> findAll() {
    return repository.findAll();
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public Bank findById(Long id) {
    return repository.findById(id).orElseThrow(() -> new NotFoundException("Bank", id));
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public Bank create(@Valid Bank value) {
    return repository.save(value);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public Bank replace(Long id, @Valid Bank value) {
    Bank existing = findById(id);
    existing.setName(value.getName());
    existing.setLegalName(value.getLegalName());
    existing.setSwiftBic(value.getSwiftBic());
    existing.setHeadquartersCountry(value.getHeadquartersCountry());
    existing.setWebsite(value.getWebsite());
    return repository.save(existing);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public void delete(Long id) {
    if (!repository.existsById(id)) throw new NotFoundException("Bank", id);
    repository.deleteById(id);
  }
}
