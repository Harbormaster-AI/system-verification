package com.globalbank.controller;

import com.globalbank.exception.AccessDeniedException;
import com.globalbank.model.Collateral;
import com.globalbank.service.CollateralService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/collaterals")
public class CollateralController {
  private final CollateralService service;
  private final boolean publicReads;
  private final boolean publicMutations;

  public CollateralController(
      CollateralService service,
      @Value("${service.publicReads:false}") boolean publicReads,
      @Value("${service.publicMutations:false}") boolean publicMutations) {
    this.service = service;
    this.publicReads = publicReads;
    this.publicMutations = publicMutations;
  }

  @PostMapping
  public ResponseEntity<CollateralResponse> create(@Valid @RequestBody CollateralRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    Collateral value = service.create(request);
    return ResponseEntity.created(URI.create("/api/collaterals/" + value.getId()))
        .body(CollateralResponse.from(value));
  }

  @GetMapping("/{id}")
  public ResponseEntity<CollateralResponse> find(@PathVariable String id) {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(CollateralResponse.from(service.find(id)));
  }

  @GetMapping
  public ResponseEntity<List<CollateralResponse>> findAll() {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(service.findAll().stream().map(CollateralResponse::from).toList());
  }

  @PutMapping("/{id}")
  public ResponseEntity<CollateralResponse> update(
      @PathVariable String id, @Valid @RequestBody CollateralRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    return ResponseEntity.ok(CollateralResponse.from(service.update(id, request)));
  }
}
