package com.globalbank.service;

import com.globalbank.controller.AccountRequest;
import com.globalbank.model.Account;
import java.util.List;

public interface AccountService {
  Account create(AccountRequest request);

  Account find(String id);

  List<Account> findAll();

  Account update(String id, AccountRequest request);
}
