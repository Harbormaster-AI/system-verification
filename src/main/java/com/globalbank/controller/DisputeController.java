package com.globalbank.controller;

import com.globalbank.exception.AccessDeniedException;
import com.globalbank.model.Dispute;
import com.globalbank.service.DisputeService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/disputes")
public class DisputeController {
  private final DisputeService service;
  private final boolean publicReads;
  private final boolean publicMutations;

  public DisputeController(
      DisputeService service,
      @Value("${service.publicReads:false}") boolean publicReads,
      @Value("${service.publicMutations:false}") boolean publicMutations) {
    this.service = service;
    this.publicReads = publicReads;
    this.publicMutations = publicMutations;
  }

  @PostMapping
  public ResponseEntity<DisputeResponse> create(@Valid @RequestBody DisputeRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    Dispute value = service.create(request);
    return ResponseEntity.created(URI.create("/api/disputes/" + value.getId()))
        .body(DisputeResponse.from(value));
  }

  @GetMapping("/{id}")
  public ResponseEntity<DisputeResponse> find(@PathVariable String id) {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(DisputeResponse.from(service.find(id)));
  }

  @GetMapping
  public ResponseEntity<List<DisputeResponse>> findAll() {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(service.findAll().stream().map(DisputeResponse::from).toList());
  }

  @PutMapping("/{id}")
  public ResponseEntity<DisputeResponse> update(
      @PathVariable String id, @Valid @RequestBody DisputeRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    return ResponseEntity.ok(DisputeResponse.from(service.update(id, request)));
  }
}
