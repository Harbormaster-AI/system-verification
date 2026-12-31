package com.globalbank.controller;

import com.globalbank.exception.AccessDeniedException;
import com.globalbank.model.ATM;
import com.globalbank.service.ATMService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/aTMs")
public class ATMController {
  private final ATMService service;
  private final boolean publicReads;
  private final boolean publicMutations;

  public ATMController(
      ATMService service,
      @Value("${service.publicReads:false}") boolean publicReads,
      @Value("${service.publicMutations:false}") boolean publicMutations) {
    this.service = service;
    this.publicReads = publicReads;
    this.publicMutations = publicMutations;
  }

  @PostMapping
  public ResponseEntity<ATMResponse> create(@Valid @RequestBody ATMRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    ATM value = service.create(request);
    return ResponseEntity.created(URI.create("/api/aTMs/" + value.getId()))
        .body(ATMResponse.from(value));
  }

  @GetMapping("/{id}")
  public ResponseEntity<ATMResponse> find(@PathVariable String id) {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(ATMResponse.from(service.find(id)));
  }

  @GetMapping
  public ResponseEntity<List<ATMResponse>> findAll() {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(service.findAll().stream().map(ATMResponse::from).toList());
  }

  @PutMapping("/{id}")
  public ResponseEntity<ATMResponse> update(
      @PathVariable String id, @Valid @RequestBody ATMRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    return ResponseEntity.ok(ATMResponse.from(service.update(id, request)));
  }
}
