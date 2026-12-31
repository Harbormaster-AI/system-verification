package com.globalbank.controllers;

import com.globalbank.dtos.DomainPayload;
import com.globalbank.entities.ScreeningResult;
import com.globalbank.services.ScreeningResultService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/domain/screeningResult")
public class ScreeningResultController {
  private final ScreeningResultService service;

  public ScreeningResultController(ScreeningResultService service) {
    this.service = service;
  }

  @GetMapping
  public List<ScreeningResult> list() {
    return service.findAll();
  }

  @GetMapping("/{id}")
  public ScreeningResult detail(@PathVariable Long id) {
    return service.findById(id);
  }

  @PostMapping
  public ResponseEntity<ScreeningResult> create(@Valid @RequestBody DomainPayload payload) {
    ScreeningResult value = new ScreeningResult();
    payload.apply(value);
    ScreeningResult saved = service.create(value);
    return ResponseEntity.created(URI.create("/api/domain/screeningResult/" + saved.getId()))
        .body(saved);
  }

  @PutMapping("/{id}")
  public ScreeningResult replace(@PathVariable Long id, @Valid @RequestBody DomainPayload payload) {
    ScreeningResult value = new ScreeningResult();
    payload.apply(value);
    return service.replace(id, value);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
