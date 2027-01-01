package com.globalbank.services;

import com.globalbank.entities.ExchangeRate;
import com.globalbank.exceptions.NotFoundException;
import com.globalbank.repositories.ExchangeRateRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class ExchangeRateService {
  private final ExchangeRateRepository repository;

  public ExchangeRateService(ExchangeRateRepository repository) {
    this.repository = repository;
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public List<ExchangeRate> findAll() {
    return repository.findAll();
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public ExchangeRate findById(Long id) {
    return repository.findById(id).orElseThrow(() -> new NotFoundException("ExchangeRate", id));
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public ExchangeRate create(@Valid ExchangeRate value) {
    return repository.save(value);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public ExchangeRate replace(Long id, @Valid ExchangeRate value) {
    ExchangeRate existing = findById(id);
    existing.setBaseCurrency(value.getBaseCurrency());
    existing.setCounterCurrency(value.getCounterCurrency());
    existing.setRate(value.getRate());
    existing.setAsOf(value.getAsOf());
    existing.setSource(value.getSource());
    return repository.save(existing);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public void delete(Long id) {
    if (!repository.existsById(id)) throw new NotFoundException("ExchangeRate", id);
    repository.deleteById(id);
  }
}
