package com.globalbank.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import com.globalbank.entities.FundsTransfer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class FundsTransferRepositoryTest {
  @Autowired FundsTransferRepository repository;
  @Autowired jakarta.persistence.EntityManager manager;

  @Test
  void discoversRepositoryAndLongIdentity() {
    assertThat(repository).isNotNull();
    assertThat(manager.getMetamodel().entity(FundsTransfer.class).getIdType().getJavaType())
        .isEqualTo(Long.class);
  }
}
