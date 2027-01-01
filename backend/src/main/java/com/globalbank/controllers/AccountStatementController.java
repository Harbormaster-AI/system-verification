package com.globalbank.controllers;

import com.globalbank.dtos.DomainPayload;
import com.globalbank.entities.AccountStatement;
import com.globalbank.services.AccountStatementService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/domain/accountStatement")
public class AccountStatementController {
  private final AccountStatementService service;

  public AccountStatementController(AccountStatementService service) {
    this.service = service;
  }

  @GetMapping
  public List<AccountStatement> list() {
    return service.findAll();
  }

  @GetMapping("/{id}")
  public AccountStatement detail(@PathVariable Long id) {
    return service.findById(id);
  }

  @PostMapping
  public ResponseEntity<AccountStatement> create(@Valid @RequestBody DomainPayload payload) {
    AccountStatement value = new AccountStatement();
    payload.apply(value);
    AccountStatement saved = service.create(value);
    return ResponseEntity.created(URI.create("/api/domain/accountStatement/" + saved.getId()))
        .body(saved);
  }

  @PutMapping("/{id}")
  public AccountStatement replace(
      @PathVariable Long id, @Valid @RequestBody DomainPayload payload) {
    AccountStatement value = new AccountStatement();
    payload.apply(value);
    return service.replace(id, value);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
