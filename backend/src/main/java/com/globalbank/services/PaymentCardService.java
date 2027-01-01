package com.globalbank.services;

import com.globalbank.entities.PaymentCard;
import com.globalbank.exceptions.NotFoundException;
import com.globalbank.repositories.PaymentCardRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class PaymentCardService {
  private final PaymentCardRepository repository;

  public PaymentCardService(PaymentCardRepository repository) {
    this.repository = repository;
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public List<PaymentCard> findAll() {
    return repository.findAll();
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public PaymentCard findById(Long id) {
    return repository.findById(id).orElseThrow(() -> new NotFoundException("PaymentCard", id));
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public PaymentCard create(@Valid PaymentCard value) {
    return repository.save(value);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public PaymentCard replace(Long id, @Valid PaymentCard value) {
    PaymentCard existing = findById(id);
    existing.setCardNumber(value.getCardNumber());
    existing.setCardType(value.getCardType());
    existing.setCardStatus(value.getCardStatus());
    existing.setEmbossedName(value.getEmbossedName());
    existing.setExpiryMonth(value.getExpiryMonth());
    existing.setExpiryYear(value.getExpiryYear());
    existing.setNetwork(value.getNetwork());
    return repository.save(existing);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public void delete(Long id) {
    if (!repository.existsById(id)) throw new NotFoundException("PaymentCard", id);
    repository.deleteById(id);
  }
}
