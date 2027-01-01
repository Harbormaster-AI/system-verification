package com.globalbank.controllers;

import com.globalbank.dtos.DomainPayload;
import com.globalbank.entities.Customer;
import com.globalbank.services.CustomerService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/domain/customer")
public class CustomerController {
  private final CustomerService service;

  public CustomerController(CustomerService service) {
    this.service = service;
  }

  @GetMapping
  public List<Customer> list() {
    return service.findAll();
  }

  @GetMapping("/{id}")
  public Customer detail(@PathVariable Long id) {
    return service.findById(id);
  }

  @PostMapping
  public ResponseEntity<Customer> create(@Valid @RequestBody DomainPayload payload) {
    Customer value = new Customer();
    payload.apply(value);
    Customer saved = service.create(value);
    return ResponseEntity.created(URI.create("/api/domain/customer/" + saved.getId())).body(saved);
  }

  @PutMapping("/{id}")
  public Customer replace(@PathVariable Long id, @Valid @RequestBody DomainPayload payload) {
    Customer value = new Customer();
    payload.apply(value);
    return service.replace(id, value);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
