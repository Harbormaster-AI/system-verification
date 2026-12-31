package com.globalbank.repositories;

import com.globalbank.entities.ATM;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ATMRepository extends JpaRepository<ATM, Long> {}
