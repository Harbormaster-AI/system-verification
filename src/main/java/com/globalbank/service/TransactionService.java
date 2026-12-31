package com.globalbank.service;

import com.globalbank.controller.TransactionRequest;
import com.globalbank.model.Transaction;
import java.util.List;

public interface TransactionService {
  Transaction create(TransactionRequest request);

  Transaction find(String id);

  List<Transaction> findAll();

  Transaction update(String id, TransactionRequest request);
}
