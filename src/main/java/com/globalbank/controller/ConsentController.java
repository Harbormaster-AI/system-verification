package com.globalbank.controller;

import com.globalbank.exception.AccessDeniedException;
import com.globalbank.model.Consent;
import com.globalbank.service.ConsentService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/consents")
public class ConsentController {
  private final ConsentService service;
  private final boolean publicReads;
  private final boolean publicMutations;

  public ConsentController(
      ConsentService service,
      @Value("${service.publicReads:false}") boolean publicReads,
      @Value("${service.publicMutations:false}") boolean publicMutations) {
    this.service = service;
    this.publicReads = publicReads;
    this.publicMutations = publicMutations;
  }

  @PostMapping
  public ResponseEntity<ConsentResponse> create(@Valid @RequestBody ConsentRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    Consent value = service.create(request);
    return ResponseEntity.created(URI.create("/api/consents/" + value.getId()))
        .body(ConsentResponse.from(value));
  }

  @GetMapping("/{id}")
  public ResponseEntity<ConsentResponse> find(@PathVariable String id) {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(ConsentResponse.from(service.find(id)));
  }

  @GetMapping
  public ResponseEntity<List<ConsentResponse>> findAll() {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(service.findAll().stream().map(ConsentResponse::from).toList());
  }

  @PutMapping("/{id}")
  public ResponseEntity<ConsentResponse> update(
      @PathVariable String id, @Valid @RequestBody ConsentRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    return ResponseEntity.ok(ConsentResponse.from(service.update(id, request)));
  }
}
