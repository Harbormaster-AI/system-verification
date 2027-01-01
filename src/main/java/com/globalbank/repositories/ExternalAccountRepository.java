package com.globalbank.repositories;

import com.globalbank.entities.ExternalAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExternalAccountRepository extends JpaRepository<ExternalAccount, Long> {}
