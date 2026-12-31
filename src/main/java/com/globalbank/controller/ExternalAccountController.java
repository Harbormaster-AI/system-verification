package com.globalbank.controller;

import com.globalbank.exception.AccessDeniedException;
import com.globalbank.model.ExternalAccount;
import com.globalbank.service.ExternalAccountService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/externalAccounts")
public class ExternalAccountController {
  private final ExternalAccountService service;
  private final boolean publicReads;
  private final boolean publicMutations;

  public ExternalAccountController(
      ExternalAccountService service,
      @Value("${service.publicReads:false}") boolean publicReads,
      @Value("${service.publicMutations:false}") boolean publicMutations) {
    this.service = service;
    this.publicReads = publicReads;
    this.publicMutations = publicMutations;
  }

  @PostMapping
  public ResponseEntity<ExternalAccountResponse> create(
      @Valid @RequestBody ExternalAccountRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    ExternalAccount value = service.create(request);
    return ResponseEntity.created(URI.create("/api/externalAccounts/" + value.getId()))
        .body(ExternalAccountResponse.from(value));
  }

  @GetMapping("/{id}")
  public ResponseEntity<ExternalAccountResponse> find(@PathVariable String id) {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(ExternalAccountResponse.from(service.find(id)));
  }

  @GetMapping
  public ResponseEntity<List<ExternalAccountResponse>> findAll() {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(
        service.findAll().stream().map(ExternalAccountResponse::from).toList());
  }

  @PutMapping("/{id}")
  public ResponseEntity<ExternalAccountResponse> update(
      @PathVariable String id, @Valid @RequestBody ExternalAccountRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    return ResponseEntity.ok(ExternalAccountResponse.from(service.update(id, request)));
  }
}
