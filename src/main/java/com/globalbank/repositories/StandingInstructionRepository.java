package com.globalbank.repositories;

import com.globalbank.entities.StandingInstruction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StandingInstructionRepository extends JpaRepository<StandingInstruction, Long> {}
