package com.globalbank.repository;

import com.globalbank.model.Dispute;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DisputeRepository extends MongoRepository<Dispute, String> {}
