package com.globalbank.controllers;

import com.globalbank.dtos.DomainPayload;
import com.globalbank.entities.Bank;
import com.globalbank.services.BankService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/domain/bank")
public class BankController {
  private final BankService service;

  public BankController(BankService service) {
    this.service = service;
  }

  @GetMapping
  public List<Bank> list() {
    return service.findAll();
  }

  @GetMapping("/{id}")
  public Bank detail(@PathVariable Long id) {
    return service.findById(id);
  }

  @PostMapping
  public ResponseEntity<Bank> create(@Valid @RequestBody DomainPayload payload) {
    Bank value = new Bank();
    payload.apply(value);
    Bank saved = service.create(value);
    return ResponseEntity.created(URI.create("/api/domain/bank/" + saved.getId())).body(saved);
  }

  @PutMapping("/{id}")
  public Bank replace(@PathVariable Long id, @Valid @RequestBody DomainPayload payload) {
    Bank value = new Bank();
    payload.apply(value);
    return service.replace(id, value);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
