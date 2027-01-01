package com.globalbank.services;

import com.globalbank.entities.LoanPayment;
import com.globalbank.exceptions.NotFoundException;
import com.globalbank.repositories.LoanPaymentRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class LoanPaymentService {
  private final LoanPaymentRepository repository;

  public LoanPaymentService(LoanPaymentRepository repository) {
    this.repository = repository;
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public List<LoanPayment> findAll() {
    return repository.findAll();
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public LoanPayment findById(Long id) {
    return repository.findById(id).orElseThrow(() -> new NotFoundException("LoanPayment", id));
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public LoanPayment create(@Valid LoanPayment value) {
    return repository.save(value);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public LoanPayment replace(Long id, @Valid LoanPayment value) {
    LoanPayment existing = findById(id);
    existing.setPaymentReference(value.getPaymentReference());
    existing.setAmount(value.getAmount());
    existing.setPaymentDate(value.getPaymentDate());
    existing.setMethod(value.getMethod());
    existing.setStatus(value.getStatus());
    return repository.save(existing);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public void delete(Long id) {
    if (!repository.existsById(id)) throw new NotFoundException("LoanPayment", id);
    repository.deleteById(id);
  }
}
