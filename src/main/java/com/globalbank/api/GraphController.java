package com.globalbank.api;

import com.globalbank.services.GraphService;
import java.util.List;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class GraphController {
  private final GraphService service;

  public GraphController(GraphService service) {
    this.service = service;
  }

  @GetMapping("/entities")
  public List<String> entities() {
    return service.labels();
  }

  @GetMapping("/search")
  public List<?> search(
      @RequestParam(name = "entity", required = false) String entity,
      @RequestParam(name = "q", defaultValue = "") String query) {
    return service.search(entity, query);
  }

  @GetMapping("/graph/{label}/{id}")
  public ResponseEntity<Map<String, Object>> details(
      @PathVariable String label, @PathVariable String id) {
    return service
        .details(label, id)
        .map(ResponseEntity::ok)
        .orElseGet(() -> ResponseEntity.notFound().build());
  }

  @GetMapping("/graph")
  public Map<String, List<Object>> graph() {
    return service.graph();
  }

  @ExceptionHandler(IllegalArgumentException.class)
  public ResponseEntity<Map<String, String>> invalid(IllegalArgumentException error) {
    return ResponseEntity.badRequest().body(Map.of("error", error.getMessage()));
  }
}
