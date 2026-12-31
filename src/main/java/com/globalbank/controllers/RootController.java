package com.globalbank.controllers;

import java.util.Map;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RootController {
  @GetMapping(value = "/", produces = MediaType.APPLICATION_JSON_VALUE)
  public Map<String, String> root() {
    return Map.of("status", "ok");
  }

  @GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
  public Resource spa() {
    return new ClassPathResource("static/index.html");
  }
}
