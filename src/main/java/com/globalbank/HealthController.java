package com.globalbank;

import java.util.Map;
import org.springframework.boot.health.actuate.endpoint.HealthEndpoint;
import org.springframework.boot.health.contributor.Status;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {
  private final HealthEndpoint endpoint;

  public HealthController(HealthEndpoint endpoint) {
    this.endpoint = endpoint;
  }

  @GetMapping(value = "/", produces = MediaType.APPLICATION_JSON_VALUE)
  public Map<String, String> root() {
    return Map.of("status", "ok");
  }

  @GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
  public Resource ui() {
    return new ClassPathResource("static/index.html");
  }

  @GetMapping("/health")
  public ResponseEntity<String> health() {
    Status status = endpoint.health().getStatus();
    return status.equals(Status.UP)
        ? ResponseEntity.ok("OK")
        : ResponseEntity.status(503).body(status.getCode());
  }
}
