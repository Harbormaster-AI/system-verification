package com.globalbank.service;

import com.globalbank.controller.BranchRequest;
import com.globalbank.exception.ResourceNotFoundException;
import com.globalbank.model.Branch;
import com.globalbank.repository.BranchRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class BranchServiceImpl implements BranchService {
  private final BranchRepository repository;

  public BranchServiceImpl(BranchRepository repository) {
    this.repository = repository;
  }

  @Override
  public Branch create(BranchRequest request) {
    request.validate(true);
    Branch value = new Branch();
    value.setId(UUID.randomUUID().toString());
    apply(value, request);
    return repository.save(value);
  }

  @Override
  public Branch find(String id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
  }

  @Override
  public List<Branch> findAll() {
    return repository.findAll();
  }

  @Override
  public Branch update(String id, BranchRequest request) {
    request.validate(false);
    Branch value = find(id);
    apply(value, request);
    return repository.save(value);
  }

  private void apply(Branch value, BranchRequest request) {
    if (request.has("name")) value.setName(request.getName());
    if (request.has("branchCode")) value.setBranchCode(request.getBranchCode());
    if (request.has("address")) value.setAddress(request.getAddress());
    if (request.has("phone")) value.setPhone(request.getPhone());
    if (request.has("openingHours")) value.setOpeningHours(request.getOpeningHours());
  }
}
