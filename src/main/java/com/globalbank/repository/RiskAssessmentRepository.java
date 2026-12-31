package com.globalbank.repository;

import com.globalbank.model.RiskAssessment;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RiskAssessmentRepository extends MongoRepository<RiskAssessment, String> {}
