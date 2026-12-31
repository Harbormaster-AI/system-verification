package com.globalbank.repository;

import com.globalbank.model.ScreeningResult;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ScreeningResultRepository extends MongoRepository<ScreeningResult, String> {}
