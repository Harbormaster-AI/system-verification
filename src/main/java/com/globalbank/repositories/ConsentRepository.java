package com.globalbank.repositories;

import com.globalbank.entities.Consent;
import java.util.List;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

public interface ConsentRepository extends GraphSearchRepository<Consent> {
  @Override
  default String nodeLabel() {
    return "Consent";
  }

  @Override
  @Query(
      """
    MATCH (n:`Consent`)
    WHERE
      toLower(toString(n.graphId)) CONTAINS toLower($query)
    RETURN n LIMIT $limit
    """)
  List<Consent> search(@Param("query") String query, @Param("limit") int limit);
}
