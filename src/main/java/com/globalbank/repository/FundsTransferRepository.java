package com.globalbank.repository;

import com.globalbank.model.FundsTransfer;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FundsTransferRepository extends MongoRepository<FundsTransfer, String> {}
