package com.globalbank.repositories;

import com.globalbank.entities.Dispute;
import java.util.List;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

public interface DisputeRepository extends GraphSearchRepository<Dispute> {
  @Override
  default String nodeLabel() {
    return "Dispute";
  }

  @Override
  @Query(
      """
    MATCH (n:`Dispute`)
    WHERE
      toLower(toString(n.`disputeReference`)) CONTAINS toLower($query)
       OR toLower(toString(n.`reason`)) CONTAINS toLower($query)
    RETURN n LIMIT $limit
    """)
  List<Dispute> search(@Param("query") String query, @Param("limit") int limit);
}
