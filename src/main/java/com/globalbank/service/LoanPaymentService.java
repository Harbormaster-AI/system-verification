package com.globalbank.service;

import com.globalbank.controller.LoanPaymentRequest;
import com.globalbank.model.LoanPayment;
import java.util.List;

public interface LoanPaymentService {
  LoanPayment create(LoanPaymentRequest request);

  LoanPayment find(String id);

  List<LoanPayment> findAll();

  LoanPayment update(String id, LoanPaymentRequest request);
}
