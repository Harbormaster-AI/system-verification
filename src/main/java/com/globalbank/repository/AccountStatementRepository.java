package com.globalbank.repository;

import com.globalbank.model.AccountStatement;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountStatementRepository extends MongoRepository<AccountStatement, String> {}
