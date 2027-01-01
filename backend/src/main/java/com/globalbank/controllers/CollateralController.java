package com.globalbank.controllers;

import com.globalbank.dtos.DomainPayload;
import com.globalbank.entities.Collateral;
import com.globalbank.services.CollateralService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/domain/collateral")
public class CollateralController {
  private final CollateralService service;

  public CollateralController(CollateralService service) {
    this.service = service;
  }

  @GetMapping
  public List<Collateral> list() {
    return service.findAll();
  }

  @GetMapping("/{id}")
  public Collateral detail(@PathVariable Long id) {
    return service.findById(id);
  }

  @PostMapping
  public ResponseEntity<Collateral> create(@Valid @RequestBody DomainPayload payload) {
    Collateral value = new Collateral();
    payload.apply(value);
    Collateral saved = service.create(value);
    return ResponseEntity.created(URI.create("/api/domain/collateral/" + saved.getId()))
        .body(saved);
  }

  @PutMapping("/{id}")
  public Collateral replace(@PathVariable Long id, @Valid @RequestBody DomainPayload payload) {
    Collateral value = new Collateral();
    payload.apply(value);
    return service.replace(id, value);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
