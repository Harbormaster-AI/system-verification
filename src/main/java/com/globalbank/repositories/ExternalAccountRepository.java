package com.globalbank.repositories;

import com.globalbank.entities.ExternalAccount;
import java.util.List;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

public interface ExternalAccountRepository extends GraphSearchRepository<ExternalAccount> {
  @Override
  default String nodeLabel() {
    return "ExternalAccount";
  }

  @Override
  @Query(
      """
    MATCH (n:`ExternalAccount`)
    WHERE
      toLower(toString(n.`name`)) CONTAINS toLower($query)
       OR toLower(toString(n.`bankName`)) CONTAINS toLower($query)
       OR toLower(toString(n.`country`)) CONTAINS toLower($query)
    RETURN n LIMIT $limit
    """)
  List<ExternalAccount> search(@Param("query") String query, @Param("limit") int limit);
}
