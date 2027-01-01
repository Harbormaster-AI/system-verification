package com.globalbank.controllers;

import com.globalbank.dtos.DomainPayload;
import com.globalbank.entities.Dispute;
import com.globalbank.services.DisputeService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/domain/dispute")
public class DisputeController {
  private final DisputeService service;

  public DisputeController(DisputeService service) {
    this.service = service;
  }

  @GetMapping
  public List<Dispute> list() {
    return service.findAll();
  }

  @GetMapping("/{id}")
  public Dispute detail(@PathVariable Long id) {
    return service.findById(id);
  }

  @PostMapping
  public ResponseEntity<Dispute> create(@Valid @RequestBody DomainPayload payload) {
    Dispute value = new Dispute();
    payload.apply(value);
    Dispute saved = service.create(value);
    return ResponseEntity.created(URI.create("/api/domain/dispute/" + saved.getId())).body(saved);
  }

  @PutMapping("/{id}")
  public Dispute replace(@PathVariable Long id, @Valid @RequestBody DomainPayload payload) {
    Dispute value = new Dispute();
    payload.apply(value);
    return service.replace(id, value);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
