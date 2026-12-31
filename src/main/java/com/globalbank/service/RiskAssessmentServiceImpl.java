package com.globalbank.service;

import com.globalbank.controller.RiskAssessmentRequest;
import com.globalbank.exception.ResourceNotFoundException;
import com.globalbank.model.RiskAssessment;
import com.globalbank.repository.RiskAssessmentRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class RiskAssessmentServiceImpl implements RiskAssessmentService {
  private final RiskAssessmentRepository repository;

  public RiskAssessmentServiceImpl(RiskAssessmentRepository repository) {
    this.repository = repository;
  }

  @Override
  public RiskAssessment create(RiskAssessmentRequest request) {
    request.validate(true);
    RiskAssessment value = new RiskAssessment();
    value.setId(UUID.randomUUID().toString());
    apply(value, request);
    return repository.save(value);
  }

  @Override
  public RiskAssessment find(String id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
  }

  @Override
  public List<RiskAssessment> findAll() {
    return repository.findAll();
  }

  @Override
  public RiskAssessment update(String id, RiskAssessmentRequest request) {
    request.validate(false);
    RiskAssessment value = find(id);
    apply(value, request);
    return repository.save(value);
  }

  private void apply(RiskAssessment value, RiskAssessmentRequest request) {
    if (request.has("score")) value.setScore(request.getScore());
    if (request.has("rating")) value.setRating(request.getRating());
    if (request.has("assessedOn")) value.setAssessedOn(request.getAssessedOn());
  }
}
