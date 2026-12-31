package com.globalbank.service;

import com.globalbank.controller.ScreeningResultRequest;
import com.globalbank.model.ScreeningResult;
import java.util.List;

public interface ScreeningResultService {
  ScreeningResult create(ScreeningResultRequest request);

  ScreeningResult find(String id);

  List<ScreeningResult> findAll();

  ScreeningResult update(String id, ScreeningResultRequest request);
}
