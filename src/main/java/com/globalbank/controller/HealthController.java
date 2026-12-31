package com.globalbank.controller;

import org.springframework.boot.health.actuate.endpoint.HealthEndpoint;
import org.springframework.boot.health.contributor.Status;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {
  private final HealthEndpoint endpoint;

  public HealthController(HealthEndpoint endpoint) {
    this.endpoint = endpoint;
  }

  @GetMapping("/")
  public ResponseEntity<String> root() {
    return ResponseEntity.ok("Service layer application");
  }

  @GetMapping("/health")
  public ResponseEntity<String> health() {
    Status status = endpoint.health().getStatus();
    return Status.UP.equals(status)
        ? ResponseEntity.ok("OK")
        : ResponseEntity.status(503).body(status.getCode());
  }
}
