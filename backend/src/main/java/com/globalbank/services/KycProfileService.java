package com.globalbank.services;

import com.globalbank.entities.KycProfile;
import com.globalbank.exceptions.NotFoundException;
import com.globalbank.repositories.KycProfileRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class KycProfileService {
  private final KycProfileRepository repository;

  public KycProfileService(KycProfileRepository repository) {
    this.repository = repository;
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public List<KycProfile> findAll() {
    return repository.findAll();
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public KycProfile findById(Long id) {
    return repository.findById(id).orElseThrow(() -> new NotFoundException("KycProfile", id));
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public KycProfile create(@Valid KycProfile value) {
    return repository.save(value);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public KycProfile replace(Long id, @Valid KycProfile value) {
    KycProfile existing = findById(id);
    existing.setProfileId(value.getProfileId());
    existing.setStatus(value.getStatus());
    existing.setLastReviewedOn(value.getLastReviewedOn());
    return repository.save(existing);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public void delete(Long id) {
    if (!repository.existsById(id)) throw new NotFoundException("KycProfile", id);
    repository.deleteById(id);
  }
}
