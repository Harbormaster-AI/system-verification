package com.globalbank.controller;

import com.globalbank.exception.AccessDeniedException;
import com.globalbank.model.BankingProduct;
import com.globalbank.service.BankingProductService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bankingProducts")
public class BankingProductController {
  private final BankingProductService service;
  private final boolean publicReads;
  private final boolean publicMutations;

  public BankingProductController(
      BankingProductService service,
      @Value("${service.publicReads:false}") boolean publicReads,
      @Value("${service.publicMutations:false}") boolean publicMutations) {
    this.service = service;
    this.publicReads = publicReads;
    this.publicMutations = publicMutations;
  }

  @PostMapping
  public ResponseEntity<BankingProductResponse> create(
      @Valid @RequestBody BankingProductRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    BankingProduct value = service.create(request);
    return ResponseEntity.created(URI.create("/api/bankingProducts/" + value.getId()))
        .body(BankingProductResponse.from(value));
  }

  @GetMapping("/{id}")
  public ResponseEntity<BankingProductResponse> find(@PathVariable String id) {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(BankingProductResponse.from(service.find(id)));
  }

  @GetMapping
  public ResponseEntity<List<BankingProductResponse>> findAll() {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(service.findAll().stream().map(BankingProductResponse::from).toList());
  }

  @PutMapping("/{id}")
  public ResponseEntity<BankingProductResponse> update(
      @PathVariable String id, @Valid @RequestBody BankingProductRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    return ResponseEntity.ok(BankingProductResponse.from(service.update(id, request)));
  }
}
