package com.globalbank.repository;

import com.globalbank.model.ExternalAccount;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExternalAccountRepository extends MongoRepository<ExternalAccount, String> {}
