package com.globalbank.repositories;

import com.globalbank.entities.ATM;
import java.util.List;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

public interface ATMRepository extends GraphSearchRepository<ATM> {
  @Override
  default String nodeLabel() {
    return "ATM";
  }

  @Override
  @Query(
      """
    MATCH (n:`ATM`)
    WHERE
      toLower(toString(n.`terminalId`)) CONTAINS toLower($query)
    RETURN n LIMIT $limit
    """)
  List<ATM> search(@Param("query") String query, @Param("limit") int limit);
}
