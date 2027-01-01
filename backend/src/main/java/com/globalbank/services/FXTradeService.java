package com.globalbank.services;

import com.globalbank.entities.FXTrade;
import com.globalbank.exceptions.NotFoundException;
import com.globalbank.repositories.FXTradeRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class FXTradeService {
  private final FXTradeRepository repository;

  public FXTradeService(FXTradeRepository repository) {
    this.repository = repository;
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public List<FXTrade> findAll() {
    return repository.findAll();
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public FXTrade findById(Long id) {
    return repository.findById(id).orElseThrow(() -> new NotFoundException("FXTrade", id));
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public FXTrade create(@Valid FXTrade value) {
    return repository.save(value);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public FXTrade replace(Long id, @Valid FXTrade value) {
    FXTrade existing = findById(id);
    existing.setTradeReference(value.getTradeReference());
    existing.setTradeDate(value.getTradeDate());
    existing.setSettlementDate(value.getSettlementDate());
    existing.setAmountSold(value.getAmountSold());
    existing.setAmountBought(value.getAmountBought());
    existing.setRate(value.getRate());
    existing.setStatus(value.getStatus());
    return repository.save(existing);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public void delete(Long id) {
    if (!repository.existsById(id)) throw new NotFoundException("FXTrade", id);
    repository.deleteById(id);
  }
}
