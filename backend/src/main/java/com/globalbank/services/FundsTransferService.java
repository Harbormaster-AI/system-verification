package com.globalbank.services;

import com.globalbank.entities.FundsTransfer;
import com.globalbank.exceptions.NotFoundException;
import com.globalbank.repositories.FundsTransferRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class FundsTransferService {
  private final FundsTransferRepository repository;

  public FundsTransferService(FundsTransferRepository repository) {
    this.repository = repository;
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public List<FundsTransfer> findAll() {
    return repository.findAll();
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public FundsTransfer findById(Long id) {
    return repository.findById(id).orElseThrow(() -> new NotFoundException("FundsTransfer", id));
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public FundsTransfer create(@Valid FundsTransfer value) {
    return repository.save(value);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public FundsTransfer replace(Long id, @Valid FundsTransfer value) {
    FundsTransfer existing = findById(id);
    existing.setTransferReference(value.getTransferReference());
    existing.setAmount(value.getAmount());
    existing.setRequestedDate(value.getRequestedDate());
    existing.setExecutionDate(value.getExecutionDate());
    existing.setMethod(value.getMethod());
    existing.setStatus(value.getStatus());
    existing.setPurpose(value.getPurpose());
    existing.setFeeAmount(value.getFeeAmount());
    return repository.save(existing);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public void delete(Long id) {
    if (!repository.existsById(id)) throw new NotFoundException("FundsTransfer", id);
    repository.deleteById(id);
  }
}
