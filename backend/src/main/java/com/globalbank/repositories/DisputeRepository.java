package com.globalbank.repositories;

import com.globalbank.entities.Dispute;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DisputeRepository extends JpaRepository<Dispute, Long> {}
