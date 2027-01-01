package com.globalbank.controllers;

import com.globalbank.dtos.DomainPayload;
import com.globalbank.entities.StandingInstruction;
import com.globalbank.services.StandingInstructionService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/domain/standingInstruction")
public class StandingInstructionController {
  private final StandingInstructionService service;

  public StandingInstructionController(StandingInstructionService service) {
    this.service = service;
  }

  @GetMapping
  public List<StandingInstruction> list() {
    return service.findAll();
  }

  @GetMapping("/{id}")
  public StandingInstruction detail(@PathVariable Long id) {
    return service.findById(id);
  }

  @PostMapping
  public ResponseEntity<StandingInstruction> create(@Valid @RequestBody DomainPayload payload) {
    StandingInstruction value = new StandingInstruction();
    payload.apply(value);
    StandingInstruction saved = service.create(value);
    return ResponseEntity.created(URI.create("/api/domain/standingInstruction/" + saved.getId()))
        .body(saved);
  }

  @PutMapping("/{id}")
  public StandingInstruction replace(
      @PathVariable Long id, @Valid @RequestBody DomainPayload payload) {
    StandingInstruction value = new StandingInstruction();
    payload.apply(value);
    return service.replace(id, value);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
