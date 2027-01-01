package com.globalbank.repositories;

import com.globalbank.entities.ScreeningResult;
import java.util.List;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

public interface ScreeningResultRepository extends GraphSearchRepository<ScreeningResult> {
  @Override
  default String nodeLabel() {
    return "ScreeningResult";
  }

  @Override
  @Query(
      """
    MATCH (n:`ScreeningResult`)
    WHERE
      toLower(toString(n.`provider`)) CONTAINS toLower($query)
    RETURN n LIMIT $limit
    """)
  List<ScreeningResult> search(@Param("query") String query, @Param("limit") int limit);
}
