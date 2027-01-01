package com.globalbank.repositories;

import java.util.List;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.data.repository.Repository;

@NoRepositoryBean
public interface GraphSearchRepository<T> extends Repository<T, String> {
  List<T> search(String query, int limit);

  String nodeLabel();
}
