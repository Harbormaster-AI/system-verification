package com.globalbank.controllers;

import com.globalbank.dtos.DomainPayload;
import com.globalbank.entities.ATM;
import com.globalbank.services.ATMService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/domain/aTM")
public class ATMController {
  private final ATMService service;

  public ATMController(ATMService service) {
    this.service = service;
  }

  @GetMapping
  public List<ATM> list() {
    return service.findAll();
  }

  @GetMapping("/{id}")
  public ATM detail(@PathVariable Long id) {
    return service.findById(id);
  }

  @PostMapping
  public ResponseEntity<ATM> create(@Valid @RequestBody DomainPayload payload) {
    ATM value = new ATM();
    payload.apply(value);
    ATM saved = service.create(value);
    return ResponseEntity.created(URI.create("/api/domain/aTM/" + saved.getId())).body(saved);
  }

  @PutMapping("/{id}")
  public ATM replace(@PathVariable Long id, @Valid @RequestBody DomainPayload payload) {
    ATM value = new ATM();
    payload.apply(value);
    return service.replace(id, value);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
