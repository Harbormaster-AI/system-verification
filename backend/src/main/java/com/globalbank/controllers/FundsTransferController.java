package com.globalbank.controllers;

import com.globalbank.dtos.DomainPayload;
import com.globalbank.entities.FundsTransfer;
import com.globalbank.services.FundsTransferService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/domain/fundsTransfer")
public class FundsTransferController {
  private final FundsTransferService service;

  public FundsTransferController(FundsTransferService service) {
    this.service = service;
  }

  @GetMapping
  public List<FundsTransfer> list() {
    return service.findAll();
  }

  @GetMapping("/{id}")
  public FundsTransfer detail(@PathVariable Long id) {
    return service.findById(id);
  }

  @PostMapping
  public ResponseEntity<FundsTransfer> create(@Valid @RequestBody DomainPayload payload) {
    FundsTransfer value = new FundsTransfer();
    payload.apply(value);
    FundsTransfer saved = service.create(value);
    return ResponseEntity.created(URI.create("/api/domain/fundsTransfer/" + saved.getId()))
        .body(saved);
  }

  @PutMapping("/{id}")
  public FundsTransfer replace(@PathVariable Long id, @Valid @RequestBody DomainPayload payload) {
    FundsTransfer value = new FundsTransfer();
    payload.apply(value);
    return service.replace(id, value);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
