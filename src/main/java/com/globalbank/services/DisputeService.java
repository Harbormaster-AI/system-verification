package com.globalbank.services;

import com.globalbank.entities.Dispute;
import com.globalbank.exceptions.NotFoundException;
import com.globalbank.repositories.DisputeRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class DisputeService {
  private final DisputeRepository repository;

  public DisputeService(DisputeRepository repository) {
    this.repository = repository;
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public List<Dispute> findAll() {
    return repository.findAll();
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public Dispute findById(Long id) {
    return repository.findById(id).orElseThrow(() -> new NotFoundException("Dispute", id));
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public Dispute create(@Valid Dispute value) {
    return repository.save(value);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public Dispute replace(Long id, @Valid Dispute value) {
    Dispute existing = findById(id);
    existing.setDisputeReference(value.getDisputeReference());
    existing.setRaisedOn(value.getRaisedOn());
    existing.setReason(value.getReason());
    existing.setStatus(value.getStatus());
    return repository.save(existing);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public void delete(Long id) {
    if (!repository.existsById(id)) throw new NotFoundException("Dispute", id);
    repository.deleteById(id);
  }
}
