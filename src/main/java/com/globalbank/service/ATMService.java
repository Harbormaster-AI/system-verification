package com.globalbank.service;

import com.globalbank.controller.ATMRequest;
import com.globalbank.model.ATM;
import java.util.List;

public interface ATMService {
  ATM create(ATMRequest request);

  ATM find(String id);

  List<ATM> findAll();

  ATM update(String id, ATMRequest request);
}
