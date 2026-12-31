package com.globalbank.repository;

import com.globalbank.model.IdentityDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IdentityDocumentRepository extends MongoRepository<IdentityDocument, String> {}
