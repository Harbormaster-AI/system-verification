package com.globalbank.controllers;

import com.globalbank.dtos.DomainPayload;
import com.globalbank.entities.IdentityDocument;
import com.globalbank.services.IdentityDocumentService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/domain/identityDocument")
public class IdentityDocumentController {
  private final IdentityDocumentService service;

  public IdentityDocumentController(IdentityDocumentService service) {
    this.service = service;
  }

  @GetMapping
  public List<IdentityDocument> list() {
    return service.findAll();
  }

  @GetMapping("/{id}")
  public IdentityDocument detail(@PathVariable Long id) {
    return service.findById(id);
  }

  @PostMapping
  public ResponseEntity<IdentityDocument> create(@Valid @RequestBody DomainPayload payload) {
    IdentityDocument value = new IdentityDocument();
    payload.apply(value);
    IdentityDocument saved = service.create(value);
    return ResponseEntity.created(URI.create("/api/domain/identityDocument/" + saved.getId()))
        .body(saved);
  }

  @PutMapping("/{id}")
  public IdentityDocument replace(
      @PathVariable Long id, @Valid @RequestBody DomainPayload payload) {
    IdentityDocument value = new IdentityDocument();
    payload.apply(value);
    return service.replace(id, value);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
