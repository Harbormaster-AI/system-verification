package com.globalbank.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import com.globalbank.entities.Transaction;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TransactionRepositoryTest {
  @Autowired TransactionRepository repository;
  @Autowired jakarta.persistence.EntityManager manager;

  @Test
  void discoversRepositoryAndLongIdentity() {
    assertThat(repository).isNotNull();
    assertThat(manager.getMetamodel().entity(Transaction.class).getIdType().getJavaType())
        .isEqualTo(Long.class);
  }
}
