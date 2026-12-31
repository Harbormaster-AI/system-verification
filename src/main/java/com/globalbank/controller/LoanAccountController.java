package com.globalbank.controller;

import com.globalbank.exception.AccessDeniedException;
import com.globalbank.model.LoanAccount;
import com.globalbank.service.LoanAccountService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loanAccounts")
public class LoanAccountController {
  private final LoanAccountService service;
  private final boolean publicReads;
  private final boolean publicMutations;

  public LoanAccountController(
      LoanAccountService service,
      @Value("${service.publicReads:false}") boolean publicReads,
      @Value("${service.publicMutations:false}") boolean publicMutations) {
    this.service = service;
    this.publicReads = publicReads;
    this.publicMutations = publicMutations;
  }

  @PostMapping
  public ResponseEntity<LoanAccountResponse> create(
      @Valid @RequestBody LoanAccountRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    LoanAccount value = service.create(request);
    return ResponseEntity.created(URI.create("/api/loanAccounts/" + value.getId()))
        .body(LoanAccountResponse.from(value));
  }

  @GetMapping("/{id}")
  public ResponseEntity<LoanAccountResponse> find(@PathVariable String id) {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(LoanAccountResponse.from(service.find(id)));
  }

  @GetMapping
  public ResponseEntity<List<LoanAccountResponse>> findAll() {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(service.findAll().stream().map(LoanAccountResponse::from).toList());
  }

  @PutMapping("/{id}")
  public ResponseEntity<LoanAccountResponse> update(
      @PathVariable String id, @Valid @RequestBody LoanAccountRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    return ResponseEntity.ok(LoanAccountResponse.from(service.update(id, request)));
  }
}
