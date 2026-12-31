package com.globalbank.service;

import com.globalbank.controller.DisputeRequest;
import com.globalbank.model.Dispute;
import java.util.List;

public interface DisputeService {
  Dispute create(DisputeRequest request);

  Dispute find(String id);

  List<Dispute> findAll();

  Dispute update(String id, DisputeRequest request);
}
