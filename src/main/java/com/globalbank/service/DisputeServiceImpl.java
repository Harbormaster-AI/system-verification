package com.globalbank.service;

import com.globalbank.controller.DisputeRequest;
import com.globalbank.exception.ResourceNotFoundException;
import com.globalbank.model.Dispute;
import com.globalbank.repository.DisputeRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class DisputeServiceImpl implements DisputeService {
  private final DisputeRepository repository;

  public DisputeServiceImpl(DisputeRepository repository) {
    this.repository = repository;
  }

  @Override
  public Dispute create(DisputeRequest request) {
    request.validate(true);
    Dispute value = new Dispute();
    value.setId(UUID.randomUUID().toString());
    apply(value, request);
    return repository.save(value);
  }

  @Override
  public Dispute find(String id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
  }

  @Override
  public List<Dispute> findAll() {
    return repository.findAll();
  }

  @Override
  public Dispute update(String id, DisputeRequest request) {
    request.validate(false);
    Dispute value = find(id);
    apply(value, request);
    return repository.save(value);
  }

  private void apply(Dispute value, DisputeRequest request) {
    if (request.has("disputeReference")) value.setDisputeReference(request.getDisputeReference());
    if (request.has("raisedOn")) value.setRaisedOn(request.getRaisedOn());
    if (request.has("reason")) value.setReason(request.getReason());
    if (request.has("status")) value.setStatus(request.getStatus());
  }
}
