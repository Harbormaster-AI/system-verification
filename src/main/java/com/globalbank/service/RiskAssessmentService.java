package com.globalbank.service;

import com.globalbank.controller.RiskAssessmentRequest;
import com.globalbank.model.RiskAssessment;
import java.util.List;

public interface RiskAssessmentService {
  RiskAssessment create(RiskAssessmentRequest request);

  RiskAssessment find(String id);

  List<RiskAssessment> findAll();

  RiskAssessment update(String id, RiskAssessmentRequest request);
}
