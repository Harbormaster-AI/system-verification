package com.globalbank.service;

import com.globalbank.controller.StandingInstructionRequest;
import com.globalbank.exception.ResourceNotFoundException;
import com.globalbank.model.StandingInstruction;
import com.globalbank.repository.StandingInstructionRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class StandingInstructionServiceImpl implements StandingInstructionService {
  private final StandingInstructionRepository repository;

  public StandingInstructionServiceImpl(StandingInstructionRepository repository) {
    this.repository = repository;
  }

  @Override
  public StandingInstruction create(StandingInstructionRequest request) {
    request.validate(true);
    StandingInstruction value = new StandingInstruction();
    value.setId(UUID.randomUUID().toString());
    apply(value, request);
    return repository.save(value);
  }

  @Override
  public StandingInstruction find(String id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
  }

  @Override
  public List<StandingInstruction> findAll() {
    return repository.findAll();
  }

  @Override
  public StandingInstruction update(String id, StandingInstructionRequest request) {
    request.validate(false);
    StandingInstruction value = find(id);
    apply(value, request);
    return repository.save(value);
  }

  private void apply(StandingInstruction value, StandingInstructionRequest request) {
    if (request.has("instructionId")) value.setInstructionId(request.getInstructionId());
    if (request.has("amount")) value.setAmount(request.getAmount());
    if (request.has("frequency")) value.setFrequency(request.getFrequency());
    if (request.has("nextExecutionDate"))
      value.setNextExecutionDate(request.getNextExecutionDate());
    if (request.has("status")) value.setStatus(request.getStatus());
  }
}
