package com.globalbank.service;

import com.globalbank.controller.ATMRequest;
import com.globalbank.exception.ResourceNotFoundException;
import com.globalbank.model.ATM;
import com.globalbank.repository.ATMRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class ATMServiceImpl implements ATMService {
  private final ATMRepository repository;

  public ATMServiceImpl(ATMRepository repository) {
    this.repository = repository;
  }

  @Override
  public ATM create(ATMRequest request) {
    request.validate(true);
    ATM value = new ATM();
    value.setId(UUID.randomUUID().toString());
    apply(value, request);
    return repository.save(value);
  }

  @Override
  public ATM find(String id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
  }

  @Override
  public List<ATM> findAll() {
    return repository.findAll();
  }

  @Override
  public ATM update(String id, ATMRequest request) {
    request.validate(false);
    ATM value = find(id);
    apply(value, request);
    return repository.save(value);
  }

  private void apply(ATM value, ATMRequest request) {
    if (request.has("terminalId")) value.setTerminalId(request.getTerminalId());
    if (request.has("location")) value.setLocation(request.getLocation());
    if (request.has("status")) value.setStatus(request.getStatus());
  }
}
