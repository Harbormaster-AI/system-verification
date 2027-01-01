package com.globalbank.controllers;

import com.globalbank.dtos.DomainPayload;
import com.globalbank.entities.ExternalAccount;
import com.globalbank.services.ExternalAccountService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/domain/externalAccount")
public class ExternalAccountController {
  private final ExternalAccountService service;

  public ExternalAccountController(ExternalAccountService service) {
    this.service = service;
  }

  @GetMapping
  public List<ExternalAccount> list() {
    return service.findAll();
  }

  @GetMapping("/{id}")
  public ExternalAccount detail(@PathVariable Long id) {
    return service.findById(id);
  }

  @PostMapping
  public ResponseEntity<ExternalAccount> create(@Valid @RequestBody DomainPayload payload) {
    ExternalAccount value = new ExternalAccount();
    payload.apply(value);
    ExternalAccount saved = service.create(value);
    return ResponseEntity.created(URI.create("/api/domain/externalAccount/" + saved.getId()))
        .body(saved);
  }

  @PutMapping("/{id}")
  public ExternalAccount replace(@PathVariable Long id, @Valid @RequestBody DomainPayload payload) {
    ExternalAccount value = new ExternalAccount();
    payload.apply(value);
    return service.replace(id, value);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
