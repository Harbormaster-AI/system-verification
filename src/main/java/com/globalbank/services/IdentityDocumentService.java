package com.globalbank.services;

import com.globalbank.entities.IdentityDocument;
import com.globalbank.exceptions.NotFoundException;
import com.globalbank.repositories.IdentityDocumentRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class IdentityDocumentService {
  private final IdentityDocumentRepository repository;

  public IdentityDocumentService(IdentityDocumentRepository repository) {
    this.repository = repository;
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public List<IdentityDocument> findAll() {
    return repository.findAll();
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public IdentityDocument findById(Long id) {
    return repository.findById(id).orElseThrow(() -> new NotFoundException("IdentityDocument", id));
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public IdentityDocument create(@Valid IdentityDocument value) {
    return repository.save(value);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public IdentityDocument replace(Long id, @Valid IdentityDocument value) {
    IdentityDocument existing = findById(id);
    existing.setDocumentType(value.getDocumentType());
    existing.setDocumentNumber(value.getDocumentNumber());
    existing.setIssuingCountry(value.getIssuingCountry());
    existing.setExpirationDate(value.getExpirationDate());
    return repository.save(existing);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public void delete(Long id) {
    if (!repository.existsById(id)) throw new NotFoundException("IdentityDocument", id);
    repository.deleteById(id);
  }
}
