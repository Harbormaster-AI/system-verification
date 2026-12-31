package com.globalbank.service;

import com.globalbank.controller.ExchangeRateRequest;
import com.globalbank.exception.ResourceNotFoundException;
import com.globalbank.model.ExchangeRate;
import com.globalbank.repository.ExchangeRateRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class ExchangeRateServiceImpl implements ExchangeRateService {
  private final ExchangeRateRepository repository;

  public ExchangeRateServiceImpl(ExchangeRateRepository repository) {
    this.repository = repository;
  }

  @Override
  public ExchangeRate create(ExchangeRateRequest request) {
    request.validate(true);
    ExchangeRate value = new ExchangeRate();
    value.setId(UUID.randomUUID().toString());
    apply(value, request);
    return repository.save(value);
  }

  @Override
  public ExchangeRate find(String id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
  }

  @Override
  public List<ExchangeRate> findAll() {
    return repository.findAll();
  }

  @Override
  public ExchangeRate update(String id, ExchangeRateRequest request) {
    request.validate(false);
    ExchangeRate value = find(id);
    apply(value, request);
    return repository.save(value);
  }

  private void apply(ExchangeRate value, ExchangeRateRequest request) {
    if (request.has("baseCurrency")) value.setBaseCurrency(request.getBaseCurrency());
    if (request.has("counterCurrency")) value.setCounterCurrency(request.getCounterCurrency());
    if (request.has("rate")) value.setRate(request.getRate());
    if (request.has("asOf")) value.setAsOf(request.getAsOf());
    if (request.has("source")) value.setSource(request.getSource());
  }
}
