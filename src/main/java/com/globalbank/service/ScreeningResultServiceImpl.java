package com.globalbank.service;

import com.globalbank.controller.ScreeningResultRequest;
import com.globalbank.exception.ResourceNotFoundException;
import com.globalbank.model.ScreeningResult;
import com.globalbank.repository.ScreeningResultRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class ScreeningResultServiceImpl implements ScreeningResultService {
  private final ScreeningResultRepository repository;

  public ScreeningResultServiceImpl(ScreeningResultRepository repository) {
    this.repository = repository;
  }

  @Override
  public ScreeningResult create(ScreeningResultRequest request) {
    request.validate(true);
    ScreeningResult value = new ScreeningResult();
    value.setId(UUID.randomUUID().toString());
    apply(value, request);
    return repository.save(value);
  }

  @Override
  public ScreeningResult find(String id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
  }

  @Override
  public List<ScreeningResult> findAll() {
    return repository.findAll();
  }

  @Override
  public ScreeningResult update(String id, ScreeningResultRequest request) {
    request.validate(false);
    ScreeningResult value = find(id);
    apply(value, request);
    return repository.save(value);
  }

  private void apply(ScreeningResult value, ScreeningResultRequest request) {
    if (request.has("screeningDate")) value.setScreeningDate(request.getScreeningDate());
    if (request.has("outcome")) value.setOutcome(request.getOutcome());
    if (request.has("provider")) value.setProvider(request.getProvider());
  }
}
