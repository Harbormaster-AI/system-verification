package com.globalbank.repositories;

import com.globalbank.entities.FXTrade;
import java.util.List;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

public interface FXTradeRepository extends GraphSearchRepository<FXTrade> {
  @Override
  default String nodeLabel() {
    return "FXTrade";
  }

  @Override
  @Query(
      """
    MATCH (n:`FXTrade`)
    WHERE
      toLower(toString(n.`tradeReference`)) CONTAINS toLower($query)
    RETURN n LIMIT $limit
    """)
  List<FXTrade> search(@Param("query") String query, @Param("limit") int limit);
}
