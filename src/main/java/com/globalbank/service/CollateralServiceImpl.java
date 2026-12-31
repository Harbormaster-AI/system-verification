package com.globalbank.service;

import com.globalbank.controller.CollateralRequest;
import com.globalbank.exception.ResourceNotFoundException;
import com.globalbank.model.Collateral;
import com.globalbank.repository.CollateralRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class CollateralServiceImpl implements CollateralService {
  private final CollateralRepository repository;

  public CollateralServiceImpl(CollateralRepository repository) {
    this.repository = repository;
  }

  @Override
  public Collateral create(CollateralRequest request) {
    request.validate(true);
    Collateral value = new Collateral();
    value.setId(UUID.randomUUID().toString());
    apply(value, request);
    return repository.save(value);
  }

  @Override
  public Collateral find(String id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
  }

  @Override
  public List<Collateral> findAll() {
    return repository.findAll();
  }

  @Override
  public Collateral update(String id, CollateralRequest request) {
    request.validate(false);
    Collateral value = find(id);
    apply(value, request);
    return repository.save(value);
  }

  private void apply(Collateral value, CollateralRequest request) {
    if (request.has("collateralIdentifier"))
      value.setCollateralIdentifier(request.getCollateralIdentifier());
    if (request.has("collateralType")) value.setCollateralType(request.getCollateralType());
    if (request.has("appraisedValue")) value.setAppraisedValue(request.getAppraisedValue());
    if (request.has("description")) value.setDescription(request.getDescription());
    if (request.has("location")) value.setLocation(request.getLocation());
  }
}
