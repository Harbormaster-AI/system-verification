package com.globalbank.controller;

import com.globalbank.exception.AccessDeniedException;
import com.globalbank.model.PaymentCard;
import com.globalbank.service.PaymentCardService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/paymentCards")
public class PaymentCardController {
  private final PaymentCardService service;
  private final boolean publicReads;
  private final boolean publicMutations;

  public PaymentCardController(
      PaymentCardService service,
      @Value("${service.publicReads:false}") boolean publicReads,
      @Value("${service.publicMutations:false}") boolean publicMutations) {
    this.service = service;
    this.publicReads = publicReads;
    this.publicMutations = publicMutations;
  }

  @PostMapping
  public ResponseEntity<PaymentCardResponse> create(
      @Valid @RequestBody PaymentCardRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    PaymentCard value = service.create(request);
    return ResponseEntity.created(URI.create("/api/paymentCards/" + value.getId()))
        .body(PaymentCardResponse.from(value));
  }

  @GetMapping("/{id}")
  public ResponseEntity<PaymentCardResponse> find(@PathVariable String id) {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(PaymentCardResponse.from(service.find(id)));
  }

  @GetMapping
  public ResponseEntity<List<PaymentCardResponse>> findAll() {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(service.findAll().stream().map(PaymentCardResponse::from).toList());
  }

  @PutMapping("/{id}")
  public ResponseEntity<PaymentCardResponse> update(
      @PathVariable String id, @Valid @RequestBody PaymentCardRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    return ResponseEntity.ok(PaymentCardResponse.from(service.update(id, request)));
  }
}
