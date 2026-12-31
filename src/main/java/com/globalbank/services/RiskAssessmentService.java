package com.globalbank.services;

import com.globalbank.entities.RiskAssessment;
import com.globalbank.exceptions.NotFoundException;
import com.globalbank.repositories.RiskAssessmentRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class RiskAssessmentService {
  private final RiskAssessmentRepository repository;

  public RiskAssessmentService(RiskAssessmentRepository repository) {
    this.repository = repository;
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public List<RiskAssessment> findAll() {
    return repository.findAll();
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public RiskAssessment findById(Long id) {
    return repository.findById(id).orElseThrow(() -> new NotFoundException("RiskAssessment", id));
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public RiskAssessment create(@Valid RiskAssessment value) {
    return repository.save(value);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public RiskAssessment replace(Long id, @Valid RiskAssessment value) {
    RiskAssessment existing = findById(id);
    existing.setScore(value.getScore());
    existing.setRating(value.getRating());
    existing.setAssessedOn(value.getAssessedOn());
    return repository.save(existing);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public void delete(Long id) {
    if (!repository.existsById(id)) throw new NotFoundException("RiskAssessment", id);
    repository.deleteById(id);
  }
}
