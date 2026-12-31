package com.globalbank.controllers;

import com.globalbank.dtos.DomainPayload;
import com.globalbank.entities.Branch;
import com.globalbank.services.BranchService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/domain/branch")
public class BranchController {
  private final BranchService service;

  public BranchController(BranchService service) {
    this.service = service;
  }

  @GetMapping
  public List<Branch> list() {
    return service.findAll();
  }

  @GetMapping("/{id}")
  public Branch detail(@PathVariable Long id) {
    return service.findById(id);
  }

  @PostMapping
  public ResponseEntity<Branch> create(@Valid @RequestBody DomainPayload payload) {
    Branch value = new Branch();
    payload.apply(value);
    Branch saved = service.create(value);
    return ResponseEntity.created(URI.create("/api/domain/branch/" + saved.getId())).body(saved);
  }

  @PutMapping("/{id}")
  public Branch replace(@PathVariable Long id, @Valid @RequestBody DomainPayload payload) {
    Branch value = new Branch();
    payload.apply(value);
    return service.replace(id, value);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
