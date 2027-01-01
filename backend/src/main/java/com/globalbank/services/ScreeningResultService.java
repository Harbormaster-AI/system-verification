package com.globalbank.services;

import com.globalbank.entities.ScreeningResult;
import com.globalbank.exceptions.NotFoundException;
import com.globalbank.repositories.ScreeningResultRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class ScreeningResultService {
  private final ScreeningResultRepository repository;

  public ScreeningResultService(ScreeningResultRepository repository) {
    this.repository = repository;
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public List<ScreeningResult> findAll() {
    return repository.findAll();
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public ScreeningResult findById(Long id) {
    return repository.findById(id).orElseThrow(() -> new NotFoundException("ScreeningResult", id));
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public ScreeningResult create(@Valid ScreeningResult value) {
    return repository.save(value);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public ScreeningResult replace(Long id, @Valid ScreeningResult value) {
    ScreeningResult existing = findById(id);
    existing.setScreeningDate(value.getScreeningDate());
    existing.setOutcome(value.getOutcome());
    existing.setProvider(value.getProvider());
    return repository.save(existing);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public void delete(Long id) {
    if (!repository.existsById(id)) throw new NotFoundException("ScreeningResult", id);
    repository.deleteById(id);
  }
}
