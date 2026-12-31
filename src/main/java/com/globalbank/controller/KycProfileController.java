package com.globalbank.controller;

import com.globalbank.exception.AccessDeniedException;
import com.globalbank.model.KycProfile;
import com.globalbank.service.KycProfileService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/kycProfiles")
public class KycProfileController {
  private final KycProfileService service;
  private final boolean publicReads;
  private final boolean publicMutations;

  public KycProfileController(
      KycProfileService service,
      @Value("${service.publicReads:false}") boolean publicReads,
      @Value("${service.publicMutations:false}") boolean publicMutations) {
    this.service = service;
    this.publicReads = publicReads;
    this.publicMutations = publicMutations;
  }

  @PostMapping
  public ResponseEntity<KycProfileResponse> create(@Valid @RequestBody KycProfileRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    KycProfile value = service.create(request);
    return ResponseEntity.created(URI.create("/api/kycProfiles/" + value.getId()))
        .body(KycProfileResponse.from(value));
  }

  @GetMapping("/{id}")
  public ResponseEntity<KycProfileResponse> find(@PathVariable String id) {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(KycProfileResponse.from(service.find(id)));
  }

  @GetMapping
  public ResponseEntity<List<KycProfileResponse>> findAll() {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(service.findAll().stream().map(KycProfileResponse::from).toList());
  }

  @PutMapping("/{id}")
  public ResponseEntity<KycProfileResponse> update(
      @PathVariable String id, @Valid @RequestBody KycProfileRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    return ResponseEntity.ok(KycProfileResponse.from(service.update(id, request)));
  }
}
