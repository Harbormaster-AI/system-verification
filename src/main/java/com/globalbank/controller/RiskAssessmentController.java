package com.globalbank.controller;

import com.globalbank.exception.AccessDeniedException;
import com.globalbank.model.RiskAssessment;
import com.globalbank.service.RiskAssessmentService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/riskAssessments")
public class RiskAssessmentController {
  private final RiskAssessmentService service;
  private final boolean publicReads;
  private final boolean publicMutations;

  public RiskAssessmentController(
      RiskAssessmentService service,
      @Value("${service.publicReads:false}") boolean publicReads,
      @Value("${service.publicMutations:false}") boolean publicMutations) {
    this.service = service;
    this.publicReads = publicReads;
    this.publicMutations = publicMutations;
  }

  @PostMapping
  public ResponseEntity<RiskAssessmentResponse> create(
      @Valid @RequestBody RiskAssessmentRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    RiskAssessment value = service.create(request);
    return ResponseEntity.created(URI.create("/api/riskAssessments/" + value.getId()))
        .body(RiskAssessmentResponse.from(value));
  }

  @GetMapping("/{id}")
  public ResponseEntity<RiskAssessmentResponse> find(@PathVariable String id) {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(RiskAssessmentResponse.from(service.find(id)));
  }

  @GetMapping
  public ResponseEntity<List<RiskAssessmentResponse>> findAll() {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(service.findAll().stream().map(RiskAssessmentResponse::from).toList());
  }

  @PutMapping("/{id}")
  public ResponseEntity<RiskAssessmentResponse> update(
      @PathVariable String id, @Valid @RequestBody RiskAssessmentRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    return ResponseEntity.ok(RiskAssessmentResponse.from(service.update(id, request)));
  }
}
