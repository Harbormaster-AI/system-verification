package com.globalbank.repositories;

import com.globalbank.entities.Collateral;
import java.util.List;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

public interface CollateralRepository extends GraphSearchRepository<Collateral> {
  @Override
  default String nodeLabel() {
    return "Collateral";
  }

  @Override
  @Query(
      """
    MATCH (n:`Collateral`)
    WHERE
      toLower(toString(n.`collateralIdentifier`)) CONTAINS toLower($query)
       OR toLower(toString(n.`description`)) CONTAINS toLower($query)
    RETURN n LIMIT $limit
    """)
  List<Collateral> search(@Param("query") String query, @Param("limit") int limit);
}
