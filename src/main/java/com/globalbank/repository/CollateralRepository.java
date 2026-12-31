package com.globalbank.repository;

import com.globalbank.model.Collateral;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CollateralRepository extends MongoRepository<Collateral, String> {}
