package com.globalbank.repository;

import com.globalbank.model.FXTrade;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FXTradeRepository extends MongoRepository<FXTrade, String> {}
