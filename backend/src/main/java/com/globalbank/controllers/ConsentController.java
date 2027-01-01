package com.globalbank.controllers;

import com.globalbank.dtos.DomainPayload;
import com.globalbank.entities.Consent;
import com.globalbank.services.ConsentService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/domain/consent")
public class ConsentController {
  private final ConsentService service;

  public ConsentController(ConsentService service) {
    this.service = service;
  }

  @GetMapping
  public List<Consent> list() {
    return service.findAll();
  }

  @GetMapping("/{id}")
  public Consent detail(@PathVariable Long id) {
    return service.findById(id);
  }

  @PostMapping
  public ResponseEntity<Consent> create(@Valid @RequestBody DomainPayload payload) {
    Consent value = new Consent();
    payload.apply(value);
    Consent saved = service.create(value);
    return ResponseEntity.created(URI.create("/api/domain/consent/" + saved.getId())).body(saved);
  }

  @PutMapping("/{id}")
  public Consent replace(@PathVariable Long id, @Valid @RequestBody DomainPayload payload) {
    Consent value = new Consent();
    payload.apply(value);
    return service.replace(id, value);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
