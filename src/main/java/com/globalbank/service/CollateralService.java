package com.globalbank.service;

import com.globalbank.controller.CollateralRequest;
import com.globalbank.model.Collateral;
import java.util.List;

public interface CollateralService {
  Collateral create(CollateralRequest request);

  Collateral find(String id);

  List<Collateral> findAll();

  Collateral update(String id, CollateralRequest request);
}
