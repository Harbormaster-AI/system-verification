package com.globalbank.controller;

import com.globalbank.exception.AccessDeniedException;
import com.globalbank.model.ScreeningResult;
import com.globalbank.service.ScreeningResultService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/screeningResults")
public class ScreeningResultController {
  private final ScreeningResultService service;
  private final boolean publicReads;
  private final boolean publicMutations;

  public ScreeningResultController(
      ScreeningResultService service,
      @Value("${service.publicReads:false}") boolean publicReads,
      @Value("${service.publicMutations:false}") boolean publicMutations) {
    this.service = service;
    this.publicReads = publicReads;
    this.publicMutations = publicMutations;
  }

  @PostMapping
  public ResponseEntity<ScreeningResultResponse> create(
      @Valid @RequestBody ScreeningResultRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    ScreeningResult value = service.create(request);
    return ResponseEntity.created(URI.create("/api/screeningResults/" + value.getId()))
        .body(ScreeningResultResponse.from(value));
  }

  @GetMapping("/{id}")
  public ResponseEntity<ScreeningResultResponse> find(@PathVariable String id) {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(ScreeningResultResponse.from(service.find(id)));
  }

  @GetMapping
  public ResponseEntity<List<ScreeningResultResponse>> findAll() {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(
        service.findAll().stream().map(ScreeningResultResponse::from).toList());
  }

  @PutMapping("/{id}")
  public ResponseEntity<ScreeningResultResponse> update(
      @PathVariable String id, @Valid @RequestBody ScreeningResultRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    return ResponseEntity.ok(ScreeningResultResponse.from(service.update(id, request)));
  }
}
