package com.globalbank.controllers;

import com.globalbank.dtos.DomainPayload;
import com.globalbank.entities.FeeCharge;
import com.globalbank.services.FeeChargeService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/domain/feeCharge")
public class FeeChargeController {
  private final FeeChargeService service;

  public FeeChargeController(FeeChargeService service) {
    this.service = service;
  }

  @GetMapping
  public List<FeeCharge> list() {
    return service.findAll();
  }

  @GetMapping("/{id}")
  public FeeCharge detail(@PathVariable Long id) {
    return service.findById(id);
  }

  @PostMapping
  public ResponseEntity<FeeCharge> create(@Valid @RequestBody DomainPayload payload) {
    FeeCharge value = new FeeCharge();
    payload.apply(value);
    FeeCharge saved = service.create(value);
    return ResponseEntity.created(URI.create("/api/domain/feeCharge/" + saved.getId())).body(saved);
  }

  @PutMapping("/{id}")
  public FeeCharge replace(@PathVariable Long id, @Valid @RequestBody DomainPayload payload) {
    FeeCharge value = new FeeCharge();
    payload.apply(value);
    return service.replace(id, value);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
