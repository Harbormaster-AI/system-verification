package com.globalbank.service;

import com.globalbank.controller.FeeChargeRequest;
import com.globalbank.model.FeeCharge;
import java.util.List;

public interface FeeChargeService {
  FeeCharge create(FeeChargeRequest request);

  FeeCharge find(String id);

  List<FeeCharge> findAll();

  FeeCharge update(String id, FeeChargeRequest request);
}
