package com.globalbank.services;

import com.globalbank.entities.Collateral;
import com.globalbank.exceptions.NotFoundException;
import com.globalbank.repositories.CollateralRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class CollateralService {
  private final CollateralRepository repository;

  public CollateralService(CollateralRepository repository) {
    this.repository = repository;
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public List<Collateral> findAll() {
    return repository.findAll();
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public Collateral findById(Long id) {
    return repository.findById(id).orElseThrow(() -> new NotFoundException("Collateral", id));
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public Collateral create(@Valid Collateral value) {
    return repository.save(value);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public Collateral replace(Long id, @Valid Collateral value) {
    Collateral existing = findById(id);
    existing.setCollateralIdentifier(value.getCollateralIdentifier());
    existing.setCollateralType(value.getCollateralType());
    existing.setAppraisedValue(value.getAppraisedValue());
    existing.setDescription(value.getDescription());
    existing.setLocation(value.getLocation());
    return repository.save(existing);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public void delete(Long id) {
    if (!repository.existsById(id)) throw new NotFoundException("Collateral", id);
    repository.deleteById(id);
  }
}
