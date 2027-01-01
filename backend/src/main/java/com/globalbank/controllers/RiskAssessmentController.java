package com.globalbank.controllers;

import com.globalbank.dtos.DomainPayload;
import com.globalbank.entities.RiskAssessment;
import com.globalbank.services.RiskAssessmentService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/domain/riskAssessment")
public class RiskAssessmentController {
  private final RiskAssessmentService service;

  public RiskAssessmentController(RiskAssessmentService service) {
    this.service = service;
  }

  @GetMapping
  public List<RiskAssessment> list() {
    return service.findAll();
  }

  @GetMapping("/{id}")
  public RiskAssessment detail(@PathVariable Long id) {
    return service.findById(id);
  }

  @PostMapping
  public ResponseEntity<RiskAssessment> create(@Valid @RequestBody DomainPayload payload) {
    RiskAssessment value = new RiskAssessment();
    payload.apply(value);
    RiskAssessment saved = service.create(value);
    return ResponseEntity.created(URI.create("/api/domain/riskAssessment/" + saved.getId()))
        .body(saved);
  }

  @PutMapping("/{id}")
  public RiskAssessment replace(@PathVariable Long id, @Valid @RequestBody DomainPayload payload) {
    RiskAssessment value = new RiskAssessment();
    payload.apply(value);
    return service.replace(id, value);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
