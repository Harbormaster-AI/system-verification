package com.globalbank.repositories;

import com.globalbank.entities.Collateral;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CollateralRepository extends JpaRepository<Collateral, Long> {}
