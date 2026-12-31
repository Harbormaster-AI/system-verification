package com.globalbank.services;

import com.globalbank.entities.ATM;
import com.globalbank.exceptions.NotFoundException;
import com.globalbank.repositories.ATMRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class ATMService {
  private final ATMRepository repository;

  public ATMService(ATMRepository repository) {
    this.repository = repository;
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public List<ATM> findAll() {
    return repository.findAll();
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public ATM findById(Long id) {
    return repository.findById(id).orElseThrow(() -> new NotFoundException("ATM", id));
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public ATM create(@Valid ATM value) {
    return repository.save(value);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public ATM replace(Long id, @Valid ATM value) {
    ATM existing = findById(id);
    existing.setTerminalId(value.getTerminalId());
    existing.setLocation(value.getLocation());
    existing.setStatus(value.getStatus());
    return repository.save(existing);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public void delete(Long id) {
    if (!repository.existsById(id)) throw new NotFoundException("ATM", id);
    repository.deleteById(id);
  }
}
