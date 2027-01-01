package com.globalbank.repositories;

import com.globalbank.entities.ThirdPartyProvider;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ThirdPartyProviderRepository extends JpaRepository<ThirdPartyProvider, Long> {}
