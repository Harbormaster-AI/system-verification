package com.globalbank.services;

import com.globalbank.entities.Consent;
import com.globalbank.exceptions.NotFoundException;
import com.globalbank.repositories.ConsentRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class ConsentService {
  private final ConsentRepository repository;

  public ConsentService(ConsentRepository repository) {
    this.repository = repository;
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public List<Consent> findAll() {
    return repository.findAll();
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public Consent findById(Long id) {
    return repository.findById(id).orElseThrow(() -> new NotFoundException("Consent", id));
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public Consent create(@Valid Consent value) {
    return repository.save(value);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public Consent replace(Long id, @Valid Consent value) {
    Consent existing = findById(id);
    existing.setConsentType(value.getConsentType());
    existing.setGrantedOn(value.getGrantedOn());
    existing.setExpiresOn(value.getExpiresOn());
    existing.setStatus(value.getStatus());
    return repository.save(existing);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public void delete(Long id) {
    if (!repository.existsById(id)) throw new NotFoundException("Consent", id);
    repository.deleteById(id);
  }
}
