package com.globalbank.controllers;

import com.globalbank.dtos.DomainPayload;
import com.globalbank.entities.LoanPayment;
import com.globalbank.services.LoanPaymentService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/domain/loanPayment")
public class LoanPaymentController {
  private final LoanPaymentService service;

  public LoanPaymentController(LoanPaymentService service) {
    this.service = service;
  }

  @GetMapping
  public List<LoanPayment> list() {
    return service.findAll();
  }

  @GetMapping("/{id}")
  public LoanPayment detail(@PathVariable Long id) {
    return service.findById(id);
  }

  @PostMapping
  public ResponseEntity<LoanPayment> create(@Valid @RequestBody DomainPayload payload) {
    LoanPayment value = new LoanPayment();
    payload.apply(value);
    LoanPayment saved = service.create(value);
    return ResponseEntity.created(URI.create("/api/domain/loanPayment/" + saved.getId()))
        .body(saved);
  }

  @PutMapping("/{id}")
  public LoanPayment replace(@PathVariable Long id, @Valid @RequestBody DomainPayload payload) {
    LoanPayment value = new LoanPayment();
    payload.apply(value);
    return service.replace(id, value);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
