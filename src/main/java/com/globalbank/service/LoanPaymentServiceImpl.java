package com.globalbank.service;

import com.globalbank.controller.LoanPaymentRequest;
import com.globalbank.exception.ResourceNotFoundException;
import com.globalbank.model.LoanPayment;
import com.globalbank.repository.LoanPaymentRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class LoanPaymentServiceImpl implements LoanPaymentService {
  private final LoanPaymentRepository repository;

  public LoanPaymentServiceImpl(LoanPaymentRepository repository) {
    this.repository = repository;
  }

  @Override
  public LoanPayment create(LoanPaymentRequest request) {
    request.validate(true);
    LoanPayment value = new LoanPayment();
    value.setId(UUID.randomUUID().toString());
    apply(value, request);
    return repository.save(value);
  }

  @Override
  public LoanPayment find(String id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
  }

  @Override
  public List<LoanPayment> findAll() {
    return repository.findAll();
  }

  @Override
  public LoanPayment update(String id, LoanPaymentRequest request) {
    request.validate(false);
    LoanPayment value = find(id);
    apply(value, request);
    return repository.save(value);
  }

  private void apply(LoanPayment value, LoanPaymentRequest request) {
    if (request.has("paymentReference")) value.setPaymentReference(request.getPaymentReference());
    if (request.has("amount")) value.setAmount(request.getAmount());
    if (request.has("paymentDate")) value.setPaymentDate(request.getPaymentDate());
    if (request.has("method")) value.setMethod(request.getMethod());
    if (request.has("status")) value.setStatus(request.getStatus());
  }
}
