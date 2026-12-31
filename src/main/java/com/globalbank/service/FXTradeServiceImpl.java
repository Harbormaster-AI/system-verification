package com.globalbank.service;

import com.globalbank.controller.FXTradeRequest;
import com.globalbank.exception.ResourceNotFoundException;
import com.globalbank.model.FXTrade;
import com.globalbank.repository.FXTradeRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class FXTradeServiceImpl implements FXTradeService {
  private final FXTradeRepository repository;

  public FXTradeServiceImpl(FXTradeRepository repository) {
    this.repository = repository;
  }

  @Override
  public FXTrade create(FXTradeRequest request) {
    request.validate(true);
    FXTrade value = new FXTrade();
    value.setId(UUID.randomUUID().toString());
    apply(value, request);
    return repository.save(value);
  }

  @Override
  public FXTrade find(String id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
  }

  @Override
  public List<FXTrade> findAll() {
    return repository.findAll();
  }

  @Override
  public FXTrade update(String id, FXTradeRequest request) {
    request.validate(false);
    FXTrade value = find(id);
    apply(value, request);
    return repository.save(value);
  }

  private void apply(FXTrade value, FXTradeRequest request) {
    if (request.has("tradeReference")) value.setTradeReference(request.getTradeReference());
    if (request.has("tradeDate")) value.setTradeDate(request.getTradeDate());
    if (request.has("settlementDate")) value.setSettlementDate(request.getSettlementDate());
    if (request.has("amountSold")) value.setAmountSold(request.getAmountSold());
    if (request.has("amountBought")) value.setAmountBought(request.getAmountBought());
    if (request.has("rate")) value.setRate(request.getRate());
    if (request.has("status")) value.setStatus(request.getStatus());
  }
}
