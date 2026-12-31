package com.globalbank.services;

import com.globalbank.entities.BankingProduct;
import com.globalbank.exceptions.NotFoundException;
import com.globalbank.repositories.BankingProductRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class BankingProductService {
  private final BankingProductRepository repository;

  public BankingProductService(BankingProductRepository repository) {
    this.repository = repository;
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public List<BankingProduct> findAll() {
    return repository.findAll();
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public BankingProduct findById(Long id) {
    return repository.findById(id).orElseThrow(() -> new NotFoundException("BankingProduct", id));
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public BankingProduct create(@Valid BankingProduct value) {
    return repository.save(value);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public BankingProduct replace(Long id, @Valid BankingProduct value) {
    BankingProduct existing = findById(id);
    existing.setProductCode(value.getProductCode());
    existing.setName(value.getName());
    existing.setProductCategory(value.getProductCategory());
    existing.setDescription(value.getDescription());
    return repository.save(existing);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public void delete(Long id) {
    if (!repository.existsById(id)) throw new NotFoundException("BankingProduct", id);
    repository.deleteById(id);
  }
}
