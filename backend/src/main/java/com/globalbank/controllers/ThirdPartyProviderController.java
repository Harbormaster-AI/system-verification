package com.globalbank.controllers;

import com.globalbank.dtos.DomainPayload;
import com.globalbank.entities.ThirdPartyProvider;
import com.globalbank.services.ThirdPartyProviderService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/domain/thirdPartyProvider")
public class ThirdPartyProviderController {
  private final ThirdPartyProviderService service;

  public ThirdPartyProviderController(ThirdPartyProviderService service) {
    this.service = service;
  }

  @GetMapping
  public List<ThirdPartyProvider> list() {
    return service.findAll();
  }

  @GetMapping("/{id}")
  public ThirdPartyProvider detail(@PathVariable Long id) {
    return service.findById(id);
  }

  @PostMapping
  public ResponseEntity<ThirdPartyProvider> create(@Valid @RequestBody DomainPayload payload) {
    ThirdPartyProvider value = new ThirdPartyProvider();
    payload.apply(value);
    ThirdPartyProvider saved = service.create(value);
    return ResponseEntity.created(URI.create("/api/domain/thirdPartyProvider/" + saved.getId()))
        .body(saved);
  }

  @PutMapping("/{id}")
  public ThirdPartyProvider replace(
      @PathVariable Long id, @Valid @RequestBody DomainPayload payload) {
    ThirdPartyProvider value = new ThirdPartyProvider();
    payload.apply(value);
    return service.replace(id, value);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
