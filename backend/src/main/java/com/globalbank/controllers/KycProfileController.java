package com.globalbank.controllers;

import com.globalbank.dtos.DomainPayload;
import com.globalbank.entities.KycProfile;
import com.globalbank.services.KycProfileService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/domain/kycProfile")
public class KycProfileController {
  private final KycProfileService service;

  public KycProfileController(KycProfileService service) {
    this.service = service;
  }

  @GetMapping
  public List<KycProfile> list() {
    return service.findAll();
  }

  @GetMapping("/{id}")
  public KycProfile detail(@PathVariable Long id) {
    return service.findById(id);
  }

  @PostMapping
  public ResponseEntity<KycProfile> create(@Valid @RequestBody DomainPayload payload) {
    KycProfile value = new KycProfile();
    payload.apply(value);
    KycProfile saved = service.create(value);
    return ResponseEntity.created(URI.create("/api/domain/kycProfile/" + saved.getId()))
        .body(saved);
  }

  @PutMapping("/{id}")
  public KycProfile replace(@PathVariable Long id, @Valid @RequestBody DomainPayload payload) {
    KycProfile value = new KycProfile();
    payload.apply(value);
    return service.replace(id, value);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
