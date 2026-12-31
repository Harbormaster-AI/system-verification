package com.globalbank.service;

import com.globalbank.controller.CustomerRequest;
import com.globalbank.model.Customer;
import java.util.List;

public interface CustomerService {
  Customer create(CustomerRequest request);

  Customer find(String id);

  List<Customer> findAll();

  Customer update(String id, CustomerRequest request);
}
