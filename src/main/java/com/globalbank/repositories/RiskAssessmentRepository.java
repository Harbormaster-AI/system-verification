package com.globalbank.repositories;

import com.globalbank.entities.RiskAssessment;
import java.util.List;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

public interface RiskAssessmentRepository extends GraphSearchRepository<RiskAssessment> {
  @Override
  default String nodeLabel() {
    return "RiskAssessment";
  }

  @Override
  @Query(
      """
    MATCH (n:`RiskAssessment`)
    WHERE
      toLower(toString(n.graphId)) CONTAINS toLower($query)
    RETURN n LIMIT $limit
    """)
  List<RiskAssessment> search(@Param("query") String query, @Param("limit") int limit);
}
