package com.globalbank.service;

import com.globalbank.controller.PaymentCardRequest;
import com.globalbank.exception.ResourceNotFoundException;
import com.globalbank.model.PaymentCard;
import com.globalbank.repository.PaymentCardRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class PaymentCardServiceImpl implements PaymentCardService {
  private final PaymentCardRepository repository;

  public PaymentCardServiceImpl(PaymentCardRepository repository) {
    this.repository = repository;
  }

  @Override
  public PaymentCard create(PaymentCardRequest request) {
    request.validate(true);
    PaymentCard value = new PaymentCard();
    value.setId(UUID.randomUUID().toString());
    apply(value, request);
    return repository.save(value);
  }

  @Override
  public PaymentCard find(String id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
  }

  @Override
  public List<PaymentCard> findAll() {
    return repository.findAll();
  }

  @Override
  public PaymentCard update(String id, PaymentCardRequest request) {
    request.validate(false);
    PaymentCard value = find(id);
    apply(value, request);
    return repository.save(value);
  }

  private void apply(PaymentCard value, PaymentCardRequest request) {
    if (request.has("cardNumber")) value.setCardNumber(request.getCardNumber());
    if (request.has("cardType")) value.setCardType(request.getCardType());
    if (request.has("cardStatus")) value.setCardStatus(request.getCardStatus());
    if (request.has("embossedName")) value.setEmbossedName(request.getEmbossedName());
    if (request.has("expiryMonth")) value.setExpiryMonth(request.getExpiryMonth());
    if (request.has("expiryYear")) value.setExpiryYear(request.getExpiryYear());
    if (request.has("network")) value.setNetwork(request.getNetwork());
  }
}
