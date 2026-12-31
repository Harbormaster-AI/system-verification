package com.globalbank.service;

import com.globalbank.controller.FundsTransferRequest;
import com.globalbank.model.FundsTransfer;
import java.util.List;

public interface FundsTransferService {
  FundsTransfer create(FundsTransferRequest request);

  FundsTransfer find(String id);

  List<FundsTransfer> findAll();

  FundsTransfer update(String id, FundsTransferRequest request);
}
