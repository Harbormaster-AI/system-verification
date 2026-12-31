package com.globalbank.controller;

import com.globalbank.exception.AccessDeniedException;
import com.globalbank.model.FundsTransfer;
import com.globalbank.service.FundsTransferService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/fundsTransfers")
public class FundsTransferController {
  private final FundsTransferService service;
  private final boolean publicReads;
  private final boolean publicMutations;

  public FundsTransferController(
      FundsTransferService service,
      @Value("${service.publicReads:false}") boolean publicReads,
      @Value("${service.publicMutations:false}") boolean publicMutations) {
    this.service = service;
    this.publicReads = publicReads;
    this.publicMutations = publicMutations;
  }

  @PostMapping
  public ResponseEntity<FundsTransferResponse> create(
      @Valid @RequestBody FundsTransferRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    FundsTransfer value = service.create(request);
    return ResponseEntity.created(URI.create("/api/fundsTransfers/" + value.getId()))
        .body(FundsTransferResponse.from(value));
  }

  @GetMapping("/{id}")
  public ResponseEntity<FundsTransferResponse> find(@PathVariable String id) {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(FundsTransferResponse.from(service.find(id)));
  }

  @GetMapping
  public ResponseEntity<List<FundsTransferResponse>> findAll() {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(service.findAll().stream().map(FundsTransferResponse::from).toList());
  }

  @PutMapping("/{id}")
  public ResponseEntity<FundsTransferResponse> update(
      @PathVariable String id, @Valid @RequestBody FundsTransferRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    return ResponseEntity.ok(FundsTransferResponse.from(service.update(id, request)));
  }
}
