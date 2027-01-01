package com.globalbank.services;

import com.globalbank.entities.Transaction;
import com.globalbank.exceptions.NotFoundException;
import com.globalbank.repositories.TransactionRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class TransactionService {
  private final TransactionRepository repository;

  public TransactionService(TransactionRepository repository) {
    this.repository = repository;
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public List<Transaction> findAll() {
    return repository.findAll();
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public Transaction findById(Long id) {
    return repository.findById(id).orElseThrow(() -> new NotFoundException("Transaction", id));
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public Transaction create(@Valid Transaction value) {
    return repository.save(value);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public Transaction replace(Long id, @Valid Transaction value) {
    Transaction existing = findById(id);
    existing.setBookingDate(value.getBookingDate());
    existing.setValueDate(value.getValueDate());
    existing.setAmount(value.getAmount());
    existing.setDirection(value.getDirection());
    existing.setTransactionType(value.getTransactionType());
    existing.setStatus(value.getStatus());
    existing.setDescription(value.getDescription());
    existing.setChannel(value.getChannel());
    return repository.save(existing);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public void delete(Long id) {
    if (!repository.existsById(id)) throw new NotFoundException("Transaction", id);
    repository.deleteById(id);
  }
}
