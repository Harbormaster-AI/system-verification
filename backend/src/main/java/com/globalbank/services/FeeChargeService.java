package com.globalbank.services;

import com.globalbank.entities.FeeCharge;
import com.globalbank.exceptions.NotFoundException;
import com.globalbank.repositories.FeeChargeRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class FeeChargeService {
  private final FeeChargeRepository repository;

  public FeeChargeService(FeeChargeRepository repository) {
    this.repository = repository;
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public List<FeeCharge> findAll() {
    return repository.findAll();
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public FeeCharge findById(Long id) {
    return repository.findById(id).orElseThrow(() -> new NotFoundException("FeeCharge", id));
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public FeeCharge create(@Valid FeeCharge value) {
    return repository.save(value);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public FeeCharge replace(Long id, @Valid FeeCharge value) {
    FeeCharge existing = findById(id);
    existing.setFeeCode(value.getFeeCode());
    existing.setFeeType(value.getFeeType());
    existing.setAmount(value.getAmount());
    existing.setAppliedOn(value.getAppliedOn());
    return repository.save(existing);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public void delete(Long id) {
    if (!repository.existsById(id)) throw new NotFoundException("FeeCharge", id);
    repository.deleteById(id);
  }
}
