package com.globalbank.service;

import com.globalbank.controller.ThirdPartyProviderRequest;
import com.globalbank.exception.ResourceNotFoundException;
import com.globalbank.model.ThirdPartyProvider;
import com.globalbank.repository.ThirdPartyProviderRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class ThirdPartyProviderServiceImpl implements ThirdPartyProviderService {
  private final ThirdPartyProviderRepository repository;

  public ThirdPartyProviderServiceImpl(ThirdPartyProviderRepository repository) {
    this.repository = repository;
  }

  @Override
  public ThirdPartyProvider create(ThirdPartyProviderRequest request) {
    request.validate(true);
    ThirdPartyProvider value = new ThirdPartyProvider();
    value.setId(UUID.randomUUID().toString());
    apply(value, request);
    return repository.save(value);
  }

  @Override
  public ThirdPartyProvider find(String id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
  }

  @Override
  public List<ThirdPartyProvider> findAll() {
    return repository.findAll();
  }

  @Override
  public ThirdPartyProvider update(String id, ThirdPartyProviderRequest request) {
    request.validate(false);
    ThirdPartyProvider value = find(id);
    apply(value, request);
    return repository.save(value);
  }

  private void apply(ThirdPartyProvider value, ThirdPartyProviderRequest request) {
    if (request.has("name")) value.setName(request.getName());
    if (request.has("registrationId")) value.setRegistrationId(request.getRegistrationId());
    if (request.has("website")) value.setWebsite(request.getWebsite());
  }
}
