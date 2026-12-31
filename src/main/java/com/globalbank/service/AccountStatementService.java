package com.globalbank.service;

import com.globalbank.controller.AccountStatementRequest;
import com.globalbank.model.AccountStatement;
import java.util.List;

public interface AccountStatementService {
  AccountStatement create(AccountStatementRequest request);

  AccountStatement find(String id);

  List<AccountStatement> findAll();

  AccountStatement update(String id, AccountStatementRequest request);
}
