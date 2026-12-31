package com.globalbank.service;

import com.globalbank.controller.FeeChargeRequest;
import com.globalbank.exception.ResourceNotFoundException;
import com.globalbank.model.FeeCharge;
import com.globalbank.repository.FeeChargeRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class FeeChargeServiceImpl implements FeeChargeService {
  private final FeeChargeRepository repository;

  public FeeChargeServiceImpl(FeeChargeRepository repository) {
    this.repository = repository;
  }

  @Override
  public FeeCharge create(FeeChargeRequest request) {
    request.validate(true);
    FeeCharge value = new FeeCharge();
    value.setId(UUID.randomUUID().toString());
    apply(value, request);
    return repository.save(value);
  }

  @Override
  public FeeCharge find(String id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
  }

  @Override
  public List<FeeCharge> findAll() {
    return repository.findAll();
  }

  @Override
  public FeeCharge update(String id, FeeChargeRequest request) {
    request.validate(false);
    FeeCharge value = find(id);
    apply(value, request);
    return repository.save(value);
  }

  private void apply(FeeCharge value, FeeChargeRequest request) {
    if (request.has("feeCode")) value.setFeeCode(request.getFeeCode());
    if (request.has("feeType")) value.setFeeType(request.getFeeType());
    if (request.has("amount")) value.setAmount(request.getAmount());
    if (request.has("appliedOn")) value.setAppliedOn(request.getAppliedOn());
  }
}
