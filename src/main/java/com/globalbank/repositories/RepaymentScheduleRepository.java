package com.globalbank.repositories;

import com.globalbank.entities.RepaymentSchedule;
import java.util.List;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

public interface RepaymentScheduleRepository extends GraphSearchRepository<RepaymentSchedule> {
  @Override
  default String nodeLabel() {
    return "RepaymentSchedule";
  }

  @Override
  @Query(
      """
    MATCH (n:`RepaymentSchedule`)
    WHERE
      toLower(toString(n.graphId)) CONTAINS toLower($query)
    RETURN n LIMIT $limit
    """)
  List<RepaymentSchedule> search(@Param("query") String query, @Param("limit") int limit);
}
