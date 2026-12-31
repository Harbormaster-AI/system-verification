package com.globalbank.controller;

import com.globalbank.exception.AccessDeniedException;
import com.globalbank.model.LoanPayment;
import com.globalbank.service.LoanPaymentService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loanPayments")
public class LoanPaymentController {
  private final LoanPaymentService service;
  private final boolean publicReads;
  private final boolean publicMutations;

  public LoanPaymentController(
      LoanPaymentService service,
      @Value("${service.publicReads:false}") boolean publicReads,
      @Value("${service.publicMutations:false}") boolean publicMutations) {
    this.service = service;
    this.publicReads = publicReads;
    this.publicMutations = publicMutations;
  }

  @PostMapping
  public ResponseEntity<LoanPaymentResponse> create(
      @Valid @RequestBody LoanPaymentRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    LoanPayment value = service.create(request);
    return ResponseEntity.created(URI.create("/api/loanPayments/" + value.getId()))
        .body(LoanPaymentResponse.from(value));
  }

  @GetMapping("/{id}")
  public ResponseEntity<LoanPaymentResponse> find(@PathVariable String id) {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(LoanPaymentResponse.from(service.find(id)));
  }

  @GetMapping
  public ResponseEntity<List<LoanPaymentResponse>> findAll() {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(service.findAll().stream().map(LoanPaymentResponse::from).toList());
  }

  @PutMapping("/{id}")
  public ResponseEntity<LoanPaymentResponse> update(
      @PathVariable String id, @Valid @RequestBody LoanPaymentRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    return ResponseEntity.ok(LoanPaymentResponse.from(service.update(id, request)));
  }
}
