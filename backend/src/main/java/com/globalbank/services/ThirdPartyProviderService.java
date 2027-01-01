package com.globalbank.services;

import com.globalbank.entities.ThirdPartyProvider;
import com.globalbank.exceptions.NotFoundException;
import com.globalbank.repositories.ThirdPartyProviderRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class ThirdPartyProviderService {
  private final ThirdPartyProviderRepository repository;

  public ThirdPartyProviderService(ThirdPartyProviderRepository repository) {
    this.repository = repository;
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public List<ThirdPartyProvider> findAll() {
    return repository.findAll();
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public ThirdPartyProvider findById(Long id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new NotFoundException("ThirdPartyProvider", id));
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public ThirdPartyProvider create(@Valid ThirdPartyProvider value) {
    return repository.save(value);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public ThirdPartyProvider replace(Long id, @Valid ThirdPartyProvider value) {
    ThirdPartyProvider existing = findById(id);
    existing.setName(value.getName());
    existing.setRegistrationId(value.getRegistrationId());
    existing.setWebsite(value.getWebsite());
    return repository.save(existing);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public void delete(Long id) {
    if (!repository.existsById(id)) throw new NotFoundException("ThirdPartyProvider", id);
    repository.deleteById(id);
  }
}
