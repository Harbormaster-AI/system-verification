package com.globalbank.repositories;

import com.globalbank.entities.LoanAccount;
import java.util.List;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

public interface LoanAccountRepository extends GraphSearchRepository<LoanAccount> {
  @Override
  default String nodeLabel() {
    return "LoanAccount";
  }

  @Override
  @Query(
      """
    MATCH (n:`LoanAccount`)
    WHERE
      toLower(toString(n.`loanNumber`)) CONTAINS toLower($query)
       OR toLower(toString(n.`currency`)) CONTAINS toLower($query)
    RETURN n LIMIT $limit
    """)
  List<LoanAccount> search(@Param("query") String query, @Param("limit") int limit);
}
