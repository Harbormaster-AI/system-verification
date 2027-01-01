package com.globalbank.repositories;

import com.globalbank.entities.BankingProduct;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankingProductRepository extends JpaRepository<BankingProduct, Long> {}
