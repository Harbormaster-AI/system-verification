package com.globalbank.repository;

import com.globalbank.model.KycProfile;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KycProfileRepository extends MongoRepository<KycProfile, String> {}
