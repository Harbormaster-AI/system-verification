package com.globalbank.controllers;

import com.globalbank.dtos.DomainPayload;
import com.globalbank.entities.Transaction;
import com.globalbank.services.TransactionService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/domain/transaction")
public class TransactionController {
  private final TransactionService service;

  public TransactionController(TransactionService service) {
    this.service = service;
  }

  @GetMapping
  public List<Transaction> list() {
    return service.findAll();
  }

  @GetMapping("/{id}")
  public Transaction detail(@PathVariable Long id) {
    return service.findById(id);
  }

  @PostMapping
  public ResponseEntity<Transaction> create(@Valid @RequestBody DomainPayload payload) {
    Transaction value = new Transaction();
    payload.apply(value);
    Transaction saved = service.create(value);
    return ResponseEntity.created(URI.create("/api/domain/transaction/" + saved.getId()))
        .body(saved);
  }

  @PutMapping("/{id}")
  public Transaction replace(@PathVariable Long id, @Valid @RequestBody DomainPayload payload) {
    Transaction value = new Transaction();
    payload.apply(value);
    return service.replace(id, value);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
