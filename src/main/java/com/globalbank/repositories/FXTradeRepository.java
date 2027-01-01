package com.globalbank.repositories;

import com.globalbank.entities.FXTrade;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FXTradeRepository extends JpaRepository<FXTrade, Long> {}
