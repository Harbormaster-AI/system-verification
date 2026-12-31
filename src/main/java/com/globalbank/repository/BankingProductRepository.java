package com.globalbank.repository;

import com.globalbank.model.BankingProduct;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BankingProductRepository extends MongoRepository<BankingProduct, String> {}
