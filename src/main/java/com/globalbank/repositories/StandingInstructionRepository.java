package com.globalbank.repositories;

import com.globalbank.entities.StandingInstruction;
import java.util.List;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

public interface StandingInstructionRepository extends GraphSearchRepository<StandingInstruction> {
  @Override
  default String nodeLabel() {
    return "StandingInstruction";
  }

  @Override
  @Query(
      """
    MATCH (n:`StandingInstruction`)
    WHERE
      toLower(toString(n.`instructionId`)) CONTAINS toLower($query)
    RETURN n LIMIT $limit
    """)
  List<StandingInstruction> search(@Param("query") String query, @Param("limit") int limit);
}
