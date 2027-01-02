package com.globalbank.controller;

import com.globalbank.service.EventService;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class EventController {
  private final EventService service;

  public EventController(EventService service) {
    this.service = service;
  }

  @GetMapping("/")
  public Map<String, String> root() {
    return Map.of("status", "ok");
  }

  @PostMapping("/v1/events/send")
  public ResponseEntity<String> send(@RequestBody Map<String, Object> request) {
    Object key = request.get("key");
    Object payload = request.get("payload");
    if (!(key instanceof String text) || text.isBlank() || !(payload instanceof Map<?, ?> map))
      return ResponseEntity.badRequest().body("key and payload are required");
    try {
      Map<String, Object> values = new java.util.LinkedHashMap<>();
      for (var entry : map.entrySet())
        if (entry.getKey() instanceof String name) values.put(name, entry.getValue());
      service.process(text, service.fromRequest(values));
      return ResponseEntity.ok(text);
    } catch (IllegalArgumentException error) {
      return ResponseEntity.badRequest().body(error.getMessage());
    } catch (Exception error) {
      return ResponseEntity.internalServerError().body(text);
    }
  }
}
