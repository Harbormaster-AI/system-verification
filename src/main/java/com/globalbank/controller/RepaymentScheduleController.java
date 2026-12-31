package com.globalbank.controller;

import com.globalbank.exception.AccessDeniedException;
import com.globalbank.model.RepaymentSchedule;
import com.globalbank.service.RepaymentScheduleService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/repaymentSchedules")
public class RepaymentScheduleController {
  private final RepaymentScheduleService service;
  private final boolean publicReads;
  private final boolean publicMutations;

  public RepaymentScheduleController(
      RepaymentScheduleService service,
      @Value("${service.publicReads:false}") boolean publicReads,
      @Value("${service.publicMutations:false}") boolean publicMutations) {
    this.service = service;
    this.publicReads = publicReads;
    this.publicMutations = publicMutations;
  }

  @PostMapping
  public ResponseEntity<RepaymentScheduleResponse> create(
      @Valid @RequestBody RepaymentScheduleRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    RepaymentSchedule value = service.create(request);
    return ResponseEntity.created(URI.create("/api/repaymentSchedules/" + value.getId()))
        .body(RepaymentScheduleResponse.from(value));
  }

  @GetMapping("/{id}")
  public ResponseEntity<RepaymentScheduleResponse> find(@PathVariable String id) {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(RepaymentScheduleResponse.from(service.find(id)));
  }

  @GetMapping
  public ResponseEntity<List<RepaymentScheduleResponse>> findAll() {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(
        service.findAll().stream().map(RepaymentScheduleResponse::from).toList());
  }

  @PutMapping("/{id}")
  public ResponseEntity<RepaymentScheduleResponse> update(
      @PathVariable String id, @Valid @RequestBody RepaymentScheduleRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    return ResponseEntity.ok(RepaymentScheduleResponse.from(service.update(id, request)));
  }
}
