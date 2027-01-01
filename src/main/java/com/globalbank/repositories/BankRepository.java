package com.globalbank.repositories;

import com.globalbank.entities.Bank;
import java.util.List;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

public interface BankRepository extends GraphSearchRepository<Bank> {
  @Override
  default String nodeLabel() {
    return "Bank";
  }

  @Override
  @Query(
      """
    MATCH (n:`Bank`)
    WHERE
      toLower(toString(n.`name`)) CONTAINS toLower($query)
       OR toLower(toString(n.`legalName`)) CONTAINS toLower($query)
       OR toLower(toString(n.`headquartersCountry`)) CONTAINS toLower($query)
       OR toLower(toString(n.`website`)) CONTAINS toLower($query)
    RETURN n LIMIT $limit
    """)
  List<Bank> search(@Param("query") String query, @Param("limit") int limit);
}
