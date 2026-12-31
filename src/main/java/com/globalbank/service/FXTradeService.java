package com.globalbank.service;

import com.globalbank.controller.FXTradeRequest;
import com.globalbank.model.FXTrade;
import java.util.List;

public interface FXTradeService {
  FXTrade create(FXTradeRequest request);

  FXTrade find(String id);

  List<FXTrade> findAll();

  FXTrade update(String id, FXTradeRequest request);
}
