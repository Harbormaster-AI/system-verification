package com.globalbank.services;

import com.globalbank.entities.Customer;
import com.globalbank.exceptions.NotFoundException;
import com.globalbank.repositories.CustomerRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class CustomerService {
  private final CustomerRepository repository;

  public CustomerService(CustomerRepository repository) {
    this.repository = repository;
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public List<Customer> findAll() {
    return repository.findAll();
  }

  @Cacheable(cacheNames = "domain", keyGenerator = "cacheKeyGenerator")
  public Customer findById(Long id) {
    return repository.findById(id).orElseThrow(() -> new NotFoundException("Customer", id));
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public Customer create(@Valid Customer value) {
    return repository.save(value);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public Customer replace(Long id, @Valid Customer value) {
    Customer existing = findById(id);
    existing.setFirstName(value.getFirstName());
    existing.setLastName(value.getLastName());
    existing.setLegalName(value.getLegalName());
    existing.setCustomerType(value.getCustomerType());
    existing.setDateOfBirth(value.getDateOfBirth());
    existing.setTaxId(value.getTaxId());
    existing.setEmail(value.getEmail());
    existing.setPhone(value.getPhone());
    existing.setAddress(value.getAddress());
    existing.setRiskRating(value.getRiskRating());
    existing.setKycStatus(value.getKycStatus());
    return repository.save(existing);
  }

  @Transactional
  @CacheEvict(cacheNames = "domain", allEntries = true)
  public void delete(Long id) {
    if (!repository.existsById(id)) throw new NotFoundException("Customer", id);
    repository.deleteById(id);
  }
}
