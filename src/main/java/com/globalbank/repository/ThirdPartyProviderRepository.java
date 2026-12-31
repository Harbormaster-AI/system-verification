package com.globalbank.repository;

import com.globalbank.model.ThirdPartyProvider;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ThirdPartyProviderRepository extends MongoRepository<ThirdPartyProvider, String> {}
