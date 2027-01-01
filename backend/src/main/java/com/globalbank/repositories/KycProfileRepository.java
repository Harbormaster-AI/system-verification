package com.globalbank.repositories;

import com.globalbank.entities.KycProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KycProfileRepository extends JpaRepository<KycProfile, Long> {}
