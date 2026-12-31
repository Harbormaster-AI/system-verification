package com.globalbank.controller;

import com.globalbank.exception.AccessDeniedException;
import com.globalbank.model.IdentityDocument;
import com.globalbank.service.IdentityDocumentService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/identityDocuments")
public class IdentityDocumentController {
  private final IdentityDocumentService service;
  private final boolean publicReads;
  private final boolean publicMutations;

  public IdentityDocumentController(
      IdentityDocumentService service,
      @Value("${service.publicReads:false}") boolean publicReads,
      @Value("${service.publicMutations:false}") boolean publicMutations) {
    this.service = service;
    this.publicReads = publicReads;
    this.publicMutations = publicMutations;
  }

  @PostMapping
  public ResponseEntity<IdentityDocumentResponse> create(
      @Valid @RequestBody IdentityDocumentRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    IdentityDocument value = service.create(request);
    return ResponseEntity.created(URI.create("/api/identityDocuments/" + value.getId()))
        .body(IdentityDocumentResponse.from(value));
  }

  @GetMapping("/{id}")
  public ResponseEntity<IdentityDocumentResponse> find(@PathVariable String id) {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(IdentityDocumentResponse.from(service.find(id)));
  }

  @GetMapping
  public ResponseEntity<List<IdentityDocumentResponse>> findAll() {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(
        service.findAll().stream().map(IdentityDocumentResponse::from).toList());
  }

  @PutMapping("/{id}")
  public ResponseEntity<IdentityDocumentResponse> update(
      @PathVariable String id, @Valid @RequestBody IdentityDocumentRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    return ResponseEntity.ok(IdentityDocumentResponse.from(service.update(id, request)));
  }
}
