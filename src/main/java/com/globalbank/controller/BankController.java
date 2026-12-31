package com.globalbank.controller;

import com.globalbank.exception.AccessDeniedException;
import com.globalbank.model.Bank;
import com.globalbank.service.BankService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/banks")
public class BankController {
  private final BankService service;
  private final boolean publicReads;
  private final boolean publicMutations;

  public BankController(
      BankService service,
      @Value("${service.publicReads:false}") boolean publicReads,
      @Value("${service.publicMutations:false}") boolean publicMutations) {
    this.service = service;
    this.publicReads = publicReads;
    this.publicMutations = publicMutations;
  }

  @PostMapping
  public ResponseEntity<BankResponse> create(@Valid @RequestBody BankRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    Bank value = service.create(request);
    return ResponseEntity.created(URI.create("/api/banks/" + value.getId()))
        .body(BankResponse.from(value));
  }

  @GetMapping("/{id}")
  public ResponseEntity<BankResponse> find(@PathVariable String id) {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(BankResponse.from(service.find(id)));
  }

  @GetMapping
  public ResponseEntity<List<BankResponse>> findAll() {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(service.findAll().stream().map(BankResponse::from).toList());
  }

  @PutMapping("/{id}")
  public ResponseEntity<BankResponse> update(
      @PathVariable String id, @Valid @RequestBody BankRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    return ResponseEntity.ok(BankResponse.from(service.update(id, request)));
  }
}
