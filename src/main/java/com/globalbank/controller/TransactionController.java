package com.globalbank.controller;

import com.globalbank.exception.AccessDeniedException;
import com.globalbank.model.Transaction;
import com.globalbank.service.TransactionService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
  private final TransactionService service;
  private final boolean publicReads;
  private final boolean publicMutations;

  public TransactionController(
      TransactionService service,
      @Value("${service.publicReads:false}") boolean publicReads,
      @Value("${service.publicMutations:false}") boolean publicMutations) {
    this.service = service;
    this.publicReads = publicReads;
    this.publicMutations = publicMutations;
  }

  @PostMapping
  public ResponseEntity<TransactionResponse> create(
      @Valid @RequestBody TransactionRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    Transaction value = service.create(request);
    return ResponseEntity.created(URI.create("/api/transactions/" + value.getId()))
        .body(TransactionResponse.from(value));
  }

  @GetMapping("/{id}")
  public ResponseEntity<TransactionResponse> find(@PathVariable String id) {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(TransactionResponse.from(service.find(id)));
  }

  @GetMapping
  public ResponseEntity<List<TransactionResponse>> findAll() {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(service.findAll().stream().map(TransactionResponse::from).toList());
  }

  @PutMapping("/{id}")
  public ResponseEntity<TransactionResponse> update(
      @PathVariable String id, @Valid @RequestBody TransactionRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    return ResponseEntity.ok(TransactionResponse.from(service.update(id, request)));
  }
}
