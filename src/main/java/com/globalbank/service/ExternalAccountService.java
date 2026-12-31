package com.globalbank.service;

import com.globalbank.controller.ExternalAccountRequest;
import com.globalbank.model.ExternalAccount;
import java.util.List;

public interface ExternalAccountService {
  ExternalAccount create(ExternalAccountRequest request);

  ExternalAccount find(String id);

  List<ExternalAccount> findAll();

  ExternalAccount update(String id, ExternalAccountRequest request);
}
