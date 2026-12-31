package com.globalbank.service;

import com.globalbank.controller.CustomerRequest;
import com.globalbank.exception.ResourceNotFoundException;
import com.globalbank.model.Customer;
import com.globalbank.repository.CustomerRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl implements CustomerService {
  private final CustomerRepository repository;

  public CustomerServiceImpl(CustomerRepository repository) {
    this.repository = repository;
  }

  @Override
  public Customer create(CustomerRequest request) {
    request.validate(true);
    Customer value = new Customer();
    value.setId(UUID.randomUUID().toString());
    apply(value, request);
    return repository.save(value);
  }

  @Override
  public Customer find(String id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
  }

  @Override
  public List<Customer> findAll() {
    return repository.findAll();
  }

  @Override
  public Customer update(String id, CustomerRequest request) {
    request.validate(false);
    Customer value = find(id);
    apply(value, request);
    return repository.save(value);
  }

  private void apply(Customer value, CustomerRequest request) {
    if (request.has("firstName")) value.setFirstName(request.getFirstName());
    if (request.has("lastName")) value.setLastName(request.getLastName());
    if (request.has("legalName")) value.setLegalName(request.getLegalName());
    if (request.has("customerType")) value.setCustomerType(request.getCustomerType());
    if (request.has("dateOfBirth")) value.setDateOfBirth(request.getDateOfBirth());
    if (request.has("taxId")) value.setTaxId(request.getTaxId());
    if (request.has("email")) value.setEmail(request.getEmail());
    if (request.has("phone")) value.setPhone(request.getPhone());
    if (request.has("address")) value.setAddress(request.getAddress());
    if (request.has("riskRating")) value.setRiskRating(request.getRiskRating());
    if (request.has("kycStatus")) value.setKycStatus(request.getKycStatus());
  }
}
