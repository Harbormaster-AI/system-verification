package com.globalbank.controller;

import com.globalbank.exception.AccessDeniedException;
import com.globalbank.model.StandingInstruction;
import com.globalbank.service.StandingInstructionService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/standingInstructions")
public class StandingInstructionController {
  private final StandingInstructionService service;
  private final boolean publicReads;
  private final boolean publicMutations;

  public StandingInstructionController(
      StandingInstructionService service,
      @Value("${service.publicReads:false}") boolean publicReads,
      @Value("${service.publicMutations:false}") boolean publicMutations) {
    this.service = service;
    this.publicReads = publicReads;
    this.publicMutations = publicMutations;
  }

  @PostMapping
  public ResponseEntity<StandingInstructionResponse> create(
      @Valid @RequestBody StandingInstructionRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    StandingInstruction value = service.create(request);
    return ResponseEntity.created(URI.create("/api/standingInstructions/" + value.getId()))
        .body(StandingInstructionResponse.from(value));
  }

  @GetMapping("/{id}")
  public ResponseEntity<StandingInstructionResponse> find(@PathVariable String id) {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(StandingInstructionResponse.from(service.find(id)));
  }

  @GetMapping
  public ResponseEntity<List<StandingInstructionResponse>> findAll() {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(
        service.findAll().stream().map(StandingInstructionResponse::from).toList());
  }

  @PutMapping("/{id}")
  public ResponseEntity<StandingInstructionResponse> update(
      @PathVariable String id, @Valid @RequestBody StandingInstructionRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    return ResponseEntity.ok(StandingInstructionResponse.from(service.update(id, request)));
  }
}
