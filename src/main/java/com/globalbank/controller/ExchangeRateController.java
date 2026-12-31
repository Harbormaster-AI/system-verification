package com.globalbank.controller;

import com.globalbank.exception.AccessDeniedException;
import com.globalbank.model.ExchangeRate;
import com.globalbank.service.ExchangeRateService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/exchangeRates")
public class ExchangeRateController {
  private final ExchangeRateService service;
  private final boolean publicReads;
  private final boolean publicMutations;

  public ExchangeRateController(
      ExchangeRateService service,
      @Value("${service.publicReads:false}") boolean publicReads,
      @Value("${service.publicMutations:false}") boolean publicMutations) {
    this.service = service;
    this.publicReads = publicReads;
    this.publicMutations = publicMutations;
  }

  @PostMapping
  public ResponseEntity<ExchangeRateResponse> create(
      @Valid @RequestBody ExchangeRateRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    ExchangeRate value = service.create(request);
    return ResponseEntity.created(URI.create("/api/exchangeRates/" + value.getId()))
        .body(ExchangeRateResponse.from(value));
  }

  @GetMapping("/{id}")
  public ResponseEntity<ExchangeRateResponse> find(@PathVariable String id) {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(ExchangeRateResponse.from(service.find(id)));
  }

  @GetMapping
  public ResponseEntity<List<ExchangeRateResponse>> findAll() {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(service.findAll().stream().map(ExchangeRateResponse::from).toList());
  }

  @PutMapping("/{id}")
  public ResponseEntity<ExchangeRateResponse> update(
      @PathVariable String id, @Valid @RequestBody ExchangeRateRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    return ResponseEntity.ok(ExchangeRateResponse.from(service.update(id, request)));
  }
}
