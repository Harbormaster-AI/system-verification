package com.globalbank.controller;

import com.globalbank.exception.AccessDeniedException;
import com.globalbank.model.AccountStatement;
import com.globalbank.service.AccountStatementService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accountStatements")
public class AccountStatementController {
  private final AccountStatementService service;
  private final boolean publicReads;
  private final boolean publicMutations;

  public AccountStatementController(
      AccountStatementService service,
      @Value("${service.publicReads:false}") boolean publicReads,
      @Value("${service.publicMutations:false}") boolean publicMutations) {
    this.service = service;
    this.publicReads = publicReads;
    this.publicMutations = publicMutations;
  }

  @PostMapping
  public ResponseEntity<AccountStatementResponse> create(
      @Valid @RequestBody AccountStatementRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    AccountStatement value = service.create(request);
    return ResponseEntity.created(URI.create("/api/accountStatements/" + value.getId()))
        .body(AccountStatementResponse.from(value));
  }

  @GetMapping("/{id}")
  public ResponseEntity<AccountStatementResponse> find(@PathVariable String id) {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(AccountStatementResponse.from(service.find(id)));
  }

  @GetMapping
  public ResponseEntity<List<AccountStatementResponse>> findAll() {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(
        service.findAll().stream().map(AccountStatementResponse::from).toList());
  }

  @PutMapping("/{id}")
  public ResponseEntity<AccountStatementResponse> update(
      @PathVariable String id, @Valid @RequestBody AccountStatementRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    return ResponseEntity.ok(AccountStatementResponse.from(service.update(id, request)));
  }
}
