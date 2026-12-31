package com.globalbank.repository;

import com.globalbank.model.LoanAccount;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoanAccountRepository extends MongoRepository<LoanAccount, String> {}
