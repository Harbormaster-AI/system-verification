package com.globalbank.service;

import com.globalbank.controller.BankRequest;
import com.globalbank.model.Bank;
import java.util.List;

public interface BankService {
  Bank create(BankRequest request);

  Bank find(String id);

  List<Bank> findAll();

  Bank update(String id, BankRequest request);
}
