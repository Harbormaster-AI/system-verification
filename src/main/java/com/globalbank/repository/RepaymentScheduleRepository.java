package com.globalbank.repository;

import com.globalbank.model.RepaymentSchedule;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepaymentScheduleRepository extends MongoRepository<RepaymentSchedule, String> {}
