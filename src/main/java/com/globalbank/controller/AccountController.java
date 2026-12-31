package com.globalbank.controller;

import com.globalbank.exception.AccessDeniedException;
import com.globalbank.model.Account;
import com.globalbank.service.AccountService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
  private final AccountService service;
  private final boolean publicReads;
  private final boolean publicMutations;

  public AccountController(
      AccountService service,
      @Value("${service.publicReads:false}") boolean publicReads,
      @Value("${service.publicMutations:false}") boolean publicMutations) {
    this.service = service;
    this.publicReads = publicReads;
    this.publicMutations = publicMutations;
  }

  @PostMapping
  public ResponseEntity<AccountResponse> create(@Valid @RequestBody AccountRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    Account value = service.create(request);
    return ResponseEntity.created(URI.create("/api/accounts/" + value.getId()))
        .body(AccountResponse.from(value));
  }

  @GetMapping("/{id}")
  public ResponseEntity<AccountResponse> find(@PathVariable String id) {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(AccountResponse.from(service.find(id)));
  }

  @GetMapping
  public ResponseEntity<List<AccountResponse>> findAll() {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(service.findAll().stream().map(AccountResponse::from).toList());
  }

  @PutMapping("/{id}")
  public ResponseEntity<AccountResponse> update(
      @PathVariable String id, @Valid @RequestBody AccountRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    return ResponseEntity.ok(AccountResponse.from(service.update(id, request)));
  }
}
