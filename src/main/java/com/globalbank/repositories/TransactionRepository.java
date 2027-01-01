package com.globalbank.repositories;

import com.globalbank.entities.Transaction;
import java.util.List;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

public interface TransactionRepository extends GraphSearchRepository<Transaction> {
  @Override
  default String nodeLabel() {
    return "Transaction";
  }

  @Override
  @Query(
      """
    MATCH (n:`Transaction`)
    WHERE
      toLower(toString(n.`description`)) CONTAINS toLower($query)
    RETURN n LIMIT $limit
    """)
  List<Transaction> search(@Param("query") String query, @Param("limit") int limit);
}
