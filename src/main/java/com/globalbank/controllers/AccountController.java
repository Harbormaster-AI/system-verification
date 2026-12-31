package com.globalbank.controllers;

import com.globalbank.dtos.DomainPayload;
import com.globalbank.entities.Account;
import com.globalbank.services.AccountService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/domain/account")
public class AccountController {
  private final AccountService service;

  public AccountController(AccountService service) {
    this.service = service;
  }

  @GetMapping
  public List<Account> list() {
    return service.findAll();
  }

  @GetMapping("/{id}")
  public Account detail(@PathVariable Long id) {
    return service.findById(id);
  }

  @PostMapping
  public ResponseEntity<Account> create(@Valid @RequestBody DomainPayload payload) {
    Account value = new Account();
    payload.apply(value);
    Account saved = service.create(value);
    return ResponseEntity.created(URI.create("/api/domain/account/" + saved.getId())).body(saved);
  }

  @PutMapping("/{id}")
  public Account replace(@PathVariable Long id, @Valid @RequestBody DomainPayload payload) {
    Account value = new Account();
    payload.apply(value);
    return service.replace(id, value);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
