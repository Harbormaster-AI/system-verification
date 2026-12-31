package com.globalbank.service;

import com.globalbank.controller.ConsentRequest;
import com.globalbank.exception.ResourceNotFoundException;
import com.globalbank.model.Consent;
import com.globalbank.repository.ConsentRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class ConsentServiceImpl implements ConsentService {
  private final ConsentRepository repository;

  public ConsentServiceImpl(ConsentRepository repository) {
    this.repository = repository;
  }

  @Override
  public Consent create(ConsentRequest request) {
    request.validate(true);
    Consent value = new Consent();
    value.setId(UUID.randomUUID().toString());
    apply(value, request);
    return repository.save(value);
  }

  @Override
  public Consent find(String id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
  }

  @Override
  public List<Consent> findAll() {
    return repository.findAll();
  }

  @Override
  public Consent update(String id, ConsentRequest request) {
    request.validate(false);
    Consent value = find(id);
    apply(value, request);
    return repository.save(value);
  }

  private void apply(Consent value, ConsentRequest request) {
    if (request.has("consentType")) value.setConsentType(request.getConsentType());
    if (request.has("grantedOn")) value.setGrantedOn(request.getGrantedOn());
    if (request.has("expiresOn")) value.setExpiresOn(request.getExpiresOn());
    if (request.has("status")) value.setStatus(request.getStatus());
  }
}
