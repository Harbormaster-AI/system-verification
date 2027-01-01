package com.globalbank.repositories;

import com.globalbank.entities.FeeCharge;
import java.util.List;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

public interface FeeChargeRepository extends GraphSearchRepository<FeeCharge> {
  @Override
  default String nodeLabel() {
    return "FeeCharge";
  }

  @Override
  @Query(
      """
    MATCH (n:`FeeCharge`)
    WHERE
      toLower(toString(n.`feeCode`)) CONTAINS toLower($query)
    RETURN n LIMIT $limit
    """)
  List<FeeCharge> search(@Param("query") String query, @Param("limit") int limit);
}
