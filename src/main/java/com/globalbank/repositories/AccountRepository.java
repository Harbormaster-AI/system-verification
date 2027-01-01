package com.globalbank.repositories;

import com.globalbank.entities.Account;
import java.util.List;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

public interface AccountRepository extends GraphSearchRepository<Account> {
  @Override
  default String nodeLabel() {
    return "Account";
  }

  @Override
  @Query(
      """
    MATCH (n:`Account`)
    WHERE
      toLower(toString(n.`accountName`)) CONTAINS toLower($query)
       OR toLower(toString(n.`currency`)) CONTAINS toLower($query)
    RETURN n LIMIT $limit
    """)
  List<Account> search(@Param("query") String query, @Param("limit") int limit);
}
