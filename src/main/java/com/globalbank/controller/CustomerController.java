package com.globalbank.controller;

import com.globalbank.exception.AccessDeniedException;
import com.globalbank.model.Customer;
import com.globalbank.service.CustomerService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
  private final CustomerService service;
  private final boolean publicReads;
  private final boolean publicMutations;

  public CustomerController(
      CustomerService service,
      @Value("${service.publicReads:false}") boolean publicReads,
      @Value("${service.publicMutations:false}") boolean publicMutations) {
    this.service = service;
    this.publicReads = publicReads;
    this.publicMutations = publicMutations;
  }

  @PostMapping
  public ResponseEntity<CustomerResponse> create(@Valid @RequestBody CustomerRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    Customer value = service.create(request);
    return ResponseEntity.created(URI.create("/api/customers/" + value.getId()))
        .body(CustomerResponse.from(value));
  }

  @GetMapping("/{id}")
  public ResponseEntity<CustomerResponse> find(@PathVariable String id) {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(CustomerResponse.from(service.find(id)));
  }

  @GetMapping
  public ResponseEntity<List<CustomerResponse>> findAll() {
    if (!publicReads) throw new AccessDeniedException();
    return ResponseEntity.ok(service.findAll().stream().map(CustomerResponse::from).toList());
  }

  @PutMapping("/{id}")
  public ResponseEntity<CustomerResponse> update(
      @PathVariable String id, @Valid @RequestBody CustomerRequest request) {
    if (!publicMutations) throw new AccessDeniedException();
    return ResponseEntity.ok(CustomerResponse.from(service.update(id, request)));
  }
}
