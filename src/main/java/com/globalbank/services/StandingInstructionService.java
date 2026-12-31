package com.globalbank.services;

import com.globalbank.entities.StandingInstruction;
import com.globalbank.exceptions.NotFoundException;
import com.globalbank.repositories.StandingInstructionRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class StandingInstructionService {
  private final StandingInstructionRepository repository;

  public StandingInstructionService(StandingInstructionRepository repository) {
    this.repository = repository;
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public List<StandingInstruction> findAll() {
    return repository.findAll();
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public StandingInstruction findById(Long id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new NotFoundException("StandingInstruction", id));
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public StandingInstruction create(@Valid StandingInstruction value) {
    return repository.save(value);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public StandingInstruction replace(Long id, @Valid StandingInstruction value) {
    StandingInstruction existing = findById(id);
    existing.setInstructionId(value.getInstructionId());
    existing.setAmount(value.getAmount());
    existing.setFrequency(value.getFrequency());
    existing.setNextExecutionDate(value.getNextExecutionDate());
    existing.setStatus(value.getStatus());
    return repository.save(existing);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public void delete(Long id) {
    if (!repository.existsById(id)) throw new NotFoundException("StandingInstruction", id);
    repository.deleteById(id);
  }
}
