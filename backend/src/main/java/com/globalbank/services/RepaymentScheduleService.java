package com.globalbank.services;

import com.globalbank.entities.RepaymentSchedule;
import com.globalbank.exceptions.NotFoundException;
import com.globalbank.repositories.RepaymentScheduleRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class RepaymentScheduleService {
  private final RepaymentScheduleRepository repository;

  public RepaymentScheduleService(RepaymentScheduleRepository repository) {
    this.repository = repository;
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public List<RepaymentSchedule> findAll() {
    return repository.findAll();
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public RepaymentSchedule findById(Long id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new NotFoundException("RepaymentSchedule", id));
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public RepaymentSchedule create(@Valid RepaymentSchedule value) {
    return repository.save(value);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public RepaymentSchedule replace(Long id, @Valid RepaymentSchedule value) {
    RepaymentSchedule existing = findById(id);
    existing.setInstallmentNumber(value.getInstallmentNumber());
    existing.setDueDate(value.getDueDate());
    existing.setPrincipalDue(value.getPrincipalDue());
    existing.setInterestDue(value.getInterestDue());
    existing.setTotalDue(value.getTotalDue());
    existing.setStatus(value.getStatus());
    return repository.save(existing);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public void delete(Long id) {
    if (!repository.existsById(id)) throw new NotFoundException("RepaymentSchedule", id);
    repository.deleteById(id);
  }
}
