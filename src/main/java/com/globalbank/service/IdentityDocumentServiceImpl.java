package com.globalbank.service;

import com.globalbank.controller.IdentityDocumentRequest;
import com.globalbank.exception.ResourceNotFoundException;
import com.globalbank.model.IdentityDocument;
import com.globalbank.repository.IdentityDocumentRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class IdentityDocumentServiceImpl implements IdentityDocumentService {
  private final IdentityDocumentRepository repository;

  public IdentityDocumentServiceImpl(IdentityDocumentRepository repository) {
    this.repository = repository;
  }

  @Override
  public IdentityDocument create(IdentityDocumentRequest request) {
    request.validate(true);
    IdentityDocument value = new IdentityDocument();
    value.setId(UUID.randomUUID().toString());
    apply(value, request);
    return repository.save(value);
  }

  @Override
  public IdentityDocument find(String id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
  }

  @Override
  public List<IdentityDocument> findAll() {
    return repository.findAll();
  }

  @Override
  public IdentityDocument update(String id, IdentityDocumentRequest request) {
    request.validate(false);
    IdentityDocument value = find(id);
    apply(value, request);
    return repository.save(value);
  }

  private void apply(IdentityDocument value, IdentityDocumentRequest request) {
    if (request.has("documentType")) value.setDocumentType(request.getDocumentType());
    if (request.has("documentNumber")) value.setDocumentNumber(request.getDocumentNumber());
    if (request.has("issuingCountry")) value.setIssuingCountry(request.getIssuingCountry());
    if (request.has("expirationDate")) value.setExpirationDate(request.getExpirationDate());
  }
}
