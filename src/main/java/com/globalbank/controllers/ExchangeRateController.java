package com.globalbank.controllers;

import com.globalbank.dtos.DomainPayload;
import com.globalbank.entities.ExchangeRate;
import com.globalbank.services.ExchangeRateService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/domain/exchangeRate")
public class ExchangeRateController {
  private final ExchangeRateService service;

  public ExchangeRateController(ExchangeRateService service) {
    this.service = service;
  }

  @GetMapping
  public List<ExchangeRate> list() {
    return service.findAll();
  }

  @GetMapping("/{id}")
  public ExchangeRate detail(@PathVariable Long id) {
    return service.findById(id);
  }

  @PostMapping
  public ResponseEntity<ExchangeRate> create(@Valid @RequestBody DomainPayload payload) {
    ExchangeRate value = new ExchangeRate();
    payload.apply(value);
    ExchangeRate saved = service.create(value);
    return ResponseEntity.created(URI.create("/api/domain/exchangeRate/" + saved.getId()))
        .body(saved);
  }

  @PutMapping("/{id}")
  public ExchangeRate replace(@PathVariable Long id, @Valid @RequestBody DomainPayload payload) {
    ExchangeRate value = new ExchangeRate();
    payload.apply(value);
    return service.replace(id, value);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
