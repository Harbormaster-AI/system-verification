package com.globalbank.repository;

import com.globalbank.model.ATM;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ATMRepository extends MongoRepository<ATM, String> {}
