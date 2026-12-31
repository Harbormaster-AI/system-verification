package com.globalbank.service;

import com.globalbank.controller.KycProfileRequest;
import com.globalbank.exception.ResourceNotFoundException;
import com.globalbank.model.KycProfile;
import com.globalbank.repository.KycProfileRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class KycProfileServiceImpl implements KycProfileService {
  private final KycProfileRepository repository;

  public KycProfileServiceImpl(KycProfileRepository repository) {
    this.repository = repository;
  }

  @Override
  public KycProfile create(KycProfileRequest request) {
    request.validate(true);
    KycProfile value = new KycProfile();
    value.setId(UUID.randomUUID().toString());
    apply(value, request);
    return repository.save(value);
  }

  @Override
  public KycProfile find(String id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
  }

  @Override
  public List<KycProfile> findAll() {
    return repository.findAll();
  }

  @Override
  public KycProfile update(String id, KycProfileRequest request) {
    request.validate(false);
    KycProfile value = find(id);
    apply(value, request);
    return repository.save(value);
  }

  private void apply(KycProfile value, KycProfileRequest request) {
    if (request.has("profileId")) value.setProfileId(request.getProfileId());
    if (request.has("status")) value.setStatus(request.getStatus());
    if (request.has("lastReviewedOn")) value.setLastReviewedOn(request.getLastReviewedOn());
  }
}
