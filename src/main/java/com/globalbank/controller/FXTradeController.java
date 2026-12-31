package com.globalbank.controller;

import com.globalbank.exception.AccessDeniedException;
import com.globalbank.model.FXTrade;
import com.globalbank.service.FXTradeService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/fXTrades")
public class FXTradeController {
  private final FXTradeService service;
  private final boolean publicReads;
  private final boolean publicMutations;

  public FXTradeController(
      FXTradeService service,
      @Value("${service.publicReads:false}") boolean publicReads,
      @Value("${service.publicMutations:false}") boolean publicMutations) {
    this.service = service;
    this.publicReads = publicReads;
    this.publicMutations = publicMutations;
  }

  @PostMapping
  public ResponseEntity<FXTradeResponse> create(@Valid @RequestBody FXTradeRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    FXTrade value = service.create(request);
    return ResponseEntity.created(URI.create("/api/fXTrades/" + value.getId()))
        .body(FXTradeResponse.from(value));
  }

  @GetMapping("/{id}")
  public ResponseEntity<FXTradeResponse> find(@PathVariable String id) {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(FXTradeResponse.from(service.find(id)));
  }

  @GetMapping
  public ResponseEntity<List<FXTradeResponse>> findAll() {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(service.findAll().stream().map(FXTradeResponse::from).toList());
  }

  @PutMapping("/{id}")
  public ResponseEntity<FXTradeResponse> update(
      @PathVariable String id, @Valid @RequestBody FXTradeRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    return ResponseEntity.ok(FXTradeResponse.from(service.update(id, request)));
  }
}
