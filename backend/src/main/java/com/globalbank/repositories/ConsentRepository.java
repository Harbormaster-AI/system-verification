package com.globalbank.repositories;

import com.globalbank.entities.Consent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsentRepository extends JpaRepository<Consent, Long> {}
