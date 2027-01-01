package com.globalbank.repositories;

import com.globalbank.entities.FundsTransfer;
import java.util.List;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

public interface FundsTransferRepository extends GraphSearchRepository<FundsTransfer> {
  @Override
  default String nodeLabel() {
    return "FundsTransfer";
  }

  @Override
  @Query(
      """
    MATCH (n:`FundsTransfer`)
    WHERE
      toLower(toString(n.`transferReference`)) CONTAINS toLower($query)
       OR toLower(toString(n.`purpose`)) CONTAINS toLower($query)
    RETURN n LIMIT $limit
    """)
  List<FundsTransfer> search(@Param("query") String query, @Param("limit") int limit);
}
