package com.globalbank.controller;

import com.globalbank.exception.AccessDeniedException;
import com.globalbank.model.Branch;
import com.globalbank.service.BranchService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/branchs")
public class BranchController {
  private final BranchService service;
  private final boolean publicReads;
  private final boolean publicMutations;

  public BranchController(
      BranchService service,
      @Value("${service.publicReads:false}") boolean publicReads,
      @Value("${service.publicMutations:false}") boolean publicMutations) {
    this.service = service;
    this.publicReads = publicReads;
    this.publicMutations = publicMutations;
  }

  @PostMapping
  public ResponseEntity<BranchResponse> create(@Valid @RequestBody BranchRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    Branch value = service.create(request);
    return ResponseEntity.created(URI.create("/api/branchs/" + value.getId()))
        .body(BranchResponse.from(value));
  }

  @GetMapping("/{id}")
  public ResponseEntity<BranchResponse> find(@PathVariable String id) {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(BranchResponse.from(service.find(id)));
  }

  @GetMapping
  public ResponseEntity<List<BranchResponse>> findAll() {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(service.findAll().stream().map(BranchResponse::from).toList());
  }

  @PutMapping("/{id}")
  public ResponseEntity<BranchResponse> update(
      @PathVariable String id, @Valid @RequestBody BranchRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    return ResponseEntity.ok(BranchResponse.from(service.update(id, request)));
  }
}
