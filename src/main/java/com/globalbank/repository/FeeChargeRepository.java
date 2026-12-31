package com.globalbank.repository;

import com.globalbank.model.FeeCharge;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FeeChargeRepository extends MongoRepository<FeeCharge, String> {}
