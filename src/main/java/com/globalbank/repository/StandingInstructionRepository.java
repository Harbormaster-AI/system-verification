package com.globalbank.repository;

import com.globalbank.model.StandingInstruction;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StandingInstructionRepository
    extends MongoRepository<StandingInstruction, String> {}
