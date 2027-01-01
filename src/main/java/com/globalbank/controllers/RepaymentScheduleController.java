package com.globalbank.controllers;

import com.globalbank.dtos.DomainPayload;
import com.globalbank.entities.RepaymentSchedule;
import com.globalbank.services.RepaymentScheduleService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/domain/repaymentSchedule")
public class RepaymentScheduleController {
  private final RepaymentScheduleService service;

  public RepaymentScheduleController(RepaymentScheduleService service) {
    this.service = service;
  }

  @GetMapping
  public List<RepaymentSchedule> list() {
    return service.findAll();
  }

  @GetMapping("/{id}")
  public RepaymentSchedule detail(@PathVariable Long id) {
    return service.findById(id);
  }

  @PostMapping
  public ResponseEntity<RepaymentSchedule> create(@Valid @RequestBody DomainPayload payload) {
    RepaymentSchedule value = new RepaymentSchedule();
    payload.apply(value);
    RepaymentSchedule saved = service.create(value);
    return ResponseEntity.created(URI.create("/api/domain/repaymentSchedule/" + saved.getId()))
        .body(saved);
  }

  @PutMapping("/{id}")
  public RepaymentSchedule replace(
      @PathVariable Long id, @Valid @RequestBody DomainPayload payload) {
    RepaymentSchedule value = new RepaymentSchedule();
    payload.apply(value);
    return service.replace(id, value);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
