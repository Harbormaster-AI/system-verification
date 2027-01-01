package com.globalbank.controllers;

import com.globalbank.dtos.DomainPayload;
import com.globalbank.entities.FXTrade;
import com.globalbank.services.FXTradeService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/domain/fXTrade")
public class FXTradeController {
  private final FXTradeService service;

  public FXTradeController(FXTradeService service) {
    this.service = service;
  }

  @GetMapping
  public List<FXTrade> list() {
    return service.findAll();
  }

  @GetMapping("/{id}")
  public FXTrade detail(@PathVariable Long id) {
    return service.findById(id);
  }

  @PostMapping
  public ResponseEntity<FXTrade> create(@Valid @RequestBody DomainPayload payload) {
    FXTrade value = new FXTrade();
    payload.apply(value);
    FXTrade saved = service.create(value);
    return ResponseEntity.created(URI.create("/api/domain/fXTrade/" + saved.getId())).body(saved);
  }

  @PutMapping("/{id}")
  public FXTrade replace(@PathVariable Long id, @Valid @RequestBody DomainPayload payload) {
    FXTrade value = new FXTrade();
    payload.apply(value);
    return service.replace(id, value);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
