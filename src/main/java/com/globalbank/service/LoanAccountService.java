package com.globalbank.service;

import com.globalbank.controller.LoanAccountRequest;
import com.globalbank.model.LoanAccount;
import java.util.List;

public interface LoanAccountService {
  LoanAccount create(LoanAccountRequest request);

  LoanAccount find(String id);

  List<LoanAccount> findAll();

  LoanAccount update(String id, LoanAccountRequest request);
}
