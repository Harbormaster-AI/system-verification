package com.globalbank.repositories;

import com.globalbank.entities.AccountStatement;
import java.util.List;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

public interface AccountStatementRepository extends GraphSearchRepository<AccountStatement> {
  @Override
  default String nodeLabel() {
    return "AccountStatement";
  }

  @Override
  @Query(
      """
    MATCH (n:`AccountStatement`)
    WHERE
      toLower(toString(n.`statementNumber`)) CONTAINS toLower($query)
    RETURN n LIMIT $limit
    """)
  List<AccountStatement> search(@Param("query") String query, @Param("limit") int limit);
}
