package com.globalbank.controllers;

import com.globalbank.dtos.DomainPayload;
import com.globalbank.entities.LoanAccount;
import com.globalbank.services.LoanAccountService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/domain/loanAccount")
public class LoanAccountController {
  private final LoanAccountService service;

  public LoanAccountController(LoanAccountService service) {
    this.service = service;
  }

  @GetMapping
  public List<LoanAccount> list() {
    return service.findAll();
  }

  @GetMapping("/{id}")
  public LoanAccount detail(@PathVariable Long id) {
    return service.findById(id);
  }

  @PostMapping
  public ResponseEntity<LoanAccount> create(@Valid @RequestBody DomainPayload payload) {
    LoanAccount value = new LoanAccount();
    payload.apply(value);
    LoanAccount saved = service.create(value);
    return ResponseEntity.created(URI.create("/api/domain/loanAccount/" + saved.getId()))
        .body(saved);
  }

  @PutMapping("/{id}")
  public LoanAccount replace(@PathVariable Long id, @Valid @RequestBody DomainPayload payload) {
    LoanAccount value = new LoanAccount();
    payload.apply(value);
    return service.replace(id, value);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
