package com.globalbank.repository;

import com.globalbank.model.LoanPayment;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoanPaymentRepository extends MongoRepository<LoanPayment, String> {}
