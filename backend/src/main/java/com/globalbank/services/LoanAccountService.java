package com.globalbank.services;

import com.globalbank.entities.LoanAccount;
import com.globalbank.exceptions.NotFoundException;
import com.globalbank.repositories.LoanAccountRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class LoanAccountService {
  private final LoanAccountRepository repository;

  public LoanAccountService(LoanAccountRepository repository) {
    this.repository = repository;
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public List<LoanAccount> findAll() {
    return repository.findAll();
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public LoanAccount findById(Long id) {
    return repository.findById(id).orElseThrow(() -> new NotFoundException("LoanAccount", id));
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public LoanAccount create(@Valid LoanAccount value) {
    return repository.save(value);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public LoanAccount replace(Long id, @Valid LoanAccount value) {
    LoanAccount existing = findById(id);
    existing.setLoanNumber(value.getLoanNumber());
    existing.setLoanType(value.getLoanType());
    existing.setPrincipalAmount(value.getPrincipalAmount());
    existing.setOutstandingPrincipal(value.getOutstandingPrincipal());
    existing.setInterestRate(value.getInterestRate());
    existing.setRateType(value.getRateType());
    existing.setCompounding(value.getCompounding());
    existing.setStatus(value.getStatus());
    existing.setOriginationDate(value.getOriginationDate());
    existing.setMaturityDate(value.getMaturityDate());
    existing.setPaymentDayOfMonth(value.getPaymentDayOfMonth());
    existing.setCurrency(value.getCurrency());
    return repository.save(existing);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public void delete(Long id) {
    if (!repository.existsById(id)) throw new NotFoundException("LoanAccount", id);
    repository.deleteById(id);
  }
}
