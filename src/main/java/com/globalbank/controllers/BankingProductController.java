package com.globalbank.controllers;

import com.globalbank.dtos.DomainPayload;
import com.globalbank.entities.BankingProduct;
import com.globalbank.services.BankingProductService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/domain/bankingProduct")
public class BankingProductController {
  private final BankingProductService service;

  public BankingProductController(BankingProductService service) {
    this.service = service;
  }

  @GetMapping
  public List<BankingProduct> list() {
    return service.findAll();
  }

  @GetMapping("/{id}")
  public BankingProduct detail(@PathVariable Long id) {
    return service.findById(id);
  }

  @PostMapping
  public ResponseEntity<BankingProduct> create(@Valid @RequestBody DomainPayload payload) {
    BankingProduct value = new BankingProduct();
    payload.apply(value);
    BankingProduct saved = service.create(value);
    return ResponseEntity.created(URI.create("/api/domain/bankingProduct/" + saved.getId()))
        .body(saved);
  }

  @PutMapping("/{id}")
  public BankingProduct replace(@PathVariable Long id, @Valid @RequestBody DomainPayload payload) {
    BankingProduct value = new BankingProduct();
    payload.apply(value);
    return service.replace(id, value);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
