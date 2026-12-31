package com.globalbank.service;

import com.globalbank.controller.FundsTransferRequest;
import com.globalbank.exception.ResourceNotFoundException;
import com.globalbank.model.FundsTransfer;
import com.globalbank.repository.FundsTransferRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class FundsTransferServiceImpl implements FundsTransferService {
  private final FundsTransferRepository repository;

  public FundsTransferServiceImpl(FundsTransferRepository repository) {
    this.repository = repository;
  }

  @Override
  public FundsTransfer create(FundsTransferRequest request) {
    request.validate(true);
    FundsTransfer value = new FundsTransfer();
    value.setId(UUID.randomUUID().toString());
    apply(value, request);
    return repository.save(value);
  }

  @Override
  public FundsTransfer find(String id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
  }

  @Override
  public List<FundsTransfer> findAll() {
    return repository.findAll();
  }

  @Override
  public FundsTransfer update(String id, FundsTransferRequest request) {
    request.validate(false);
    FundsTransfer value = find(id);
    apply(value, request);
    return repository.save(value);
  }

  private void apply(FundsTransfer value, FundsTransferRequest request) {
    if (request.has("transferReference"))
      value.setTransferReference(request.getTransferReference());
    if (request.has("amount")) value.setAmount(request.getAmount());
    if (request.has("requestedDate")) value.setRequestedDate(request.getRequestedDate());
    if (request.has("executionDate")) value.setExecutionDate(request.getExecutionDate());
    if (request.has("method")) value.setMethod(request.getMethod());
    if (request.has("status")) value.setStatus(request.getStatus());
    if (request.has("purpose")) value.setPurpose(request.getPurpose());
    if (request.has("feeAmount")) value.setFeeAmount(request.getFeeAmount());
  }
}
