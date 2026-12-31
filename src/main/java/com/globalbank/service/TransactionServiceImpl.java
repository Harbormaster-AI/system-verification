package com.globalbank.service;

import com.globalbank.controller.TransactionRequest;
import com.globalbank.exception.ResourceNotFoundException;
import com.globalbank.model.Transaction;
import com.globalbank.repository.TransactionRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class TransactionServiceImpl implements TransactionService {
  private final TransactionRepository repository;

  public TransactionServiceImpl(TransactionRepository repository) {
    this.repository = repository;
  }

  @Override
  public Transaction create(TransactionRequest request) {
    request.validate(true);
    Transaction value = new Transaction();
    value.setId(UUID.randomUUID().toString());
    apply(value, request);
    return repository.save(value);
  }

  @Override
  public Transaction find(String id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
  }

  @Override
  public List<Transaction> findAll() {
    return repository.findAll();
  }

  @Override
  public Transaction update(String id, TransactionRequest request) {
    request.validate(false);
    Transaction value = find(id);
    apply(value, request);
    return repository.save(value);
  }

  private void apply(Transaction value, TransactionRequest request) {
    if (request.has("bookingDate")) value.setBookingDate(request.getBookingDate());
    if (request.has("valueDate")) value.setValueDate(request.getValueDate());
    if (request.has("amount")) value.setAmount(request.getAmount());
    if (request.has("direction")) value.setDirection(request.getDirection());
    if (request.has("transactionType")) value.setTransactionType(request.getTransactionType());
    if (request.has("status")) value.setStatus(request.getStatus());
    if (request.has("description")) value.setDescription(request.getDescription());
    if (request.has("channel")) value.setChannel(request.getChannel());
  }
}
