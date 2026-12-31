package com.globalbank.controller;

import com.globalbank.exception.AccessDeniedException;
import com.globalbank.model.ThirdPartyProvider;
import com.globalbank.service.ThirdPartyProviderService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/thirdPartyProviders")
public class ThirdPartyProviderController {
  private final ThirdPartyProviderService service;
  private final boolean publicReads;
  private final boolean publicMutations;

  public ThirdPartyProviderController(
      ThirdPartyProviderService service,
      @Value("${service.publicReads:false}") boolean publicReads,
      @Value("${service.publicMutations:false}") boolean publicMutations) {
    this.service = service;
    this.publicReads = publicReads;
    this.publicMutations = publicMutations;
  }

  @PostMapping
  public ResponseEntity<ThirdPartyProviderResponse> create(
      @Valid @RequestBody ThirdPartyProviderRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    ThirdPartyProvider value = service.create(request);
    return ResponseEntity.created(URI.create("/api/thirdPartyProviders/" + value.getId()))
        .body(ThirdPartyProviderResponse.from(value));
  }

  @GetMapping("/{id}")
  public ResponseEntity<ThirdPartyProviderResponse> find(@PathVariable String id) {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(ThirdPartyProviderResponse.from(service.find(id)));
  }

  @GetMapping
  public ResponseEntity<List<ThirdPartyProviderResponse>> findAll() {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(
        service.findAll().stream().map(ThirdPartyProviderResponse::from).toList());
  }

  @PutMapping("/{id}")
  public ResponseEntity<ThirdPartyProviderResponse> update(
      @PathVariable String id, @Valid @RequestBody ThirdPartyProviderRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    return ResponseEntity.ok(ThirdPartyProviderResponse.from(service.update(id, request)));
  }
}
