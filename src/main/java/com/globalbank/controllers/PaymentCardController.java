package com.globalbank.controllers;

import com.globalbank.dtos.DomainPayload;
import com.globalbank.entities.PaymentCard;
import com.globalbank.services.PaymentCardService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/domain/paymentCard")
public class PaymentCardController {
  private final PaymentCardService service;

  public PaymentCardController(PaymentCardService service) {
    this.service = service;
  }

  @GetMapping
  public List<PaymentCard> list() {
    return service.findAll();
  }

  @GetMapping("/{id}")
  public PaymentCard detail(@PathVariable Long id) {
    return service.findById(id);
  }

  @PostMapping
  public ResponseEntity<PaymentCard> create(@Valid @RequestBody DomainPayload payload) {
    PaymentCard value = new PaymentCard();
    payload.apply(value);
    PaymentCard saved = service.create(value);
    return ResponseEntity.created(URI.create("/api/domain/paymentCard/" + saved.getId()))
        .body(saved);
  }

  @PutMapping("/{id}")
  public PaymentCard replace(@PathVariable Long id, @Valid @RequestBody DomainPayload payload) {
    PaymentCard value = new PaymentCard();
    payload.apply(value);
    return service.replace(id, value);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
