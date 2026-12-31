package com.globalbank.service;

import com.globalbank.controller.ExchangeRateRequest;
import com.globalbank.model.ExchangeRate;
import java.util.List;

public interface ExchangeRateService {
  ExchangeRate create(ExchangeRateRequest request);

  ExchangeRate find(String id);

  List<ExchangeRate> findAll();

  ExchangeRate update(String id, ExchangeRateRequest request);
}
