package com.globalbank.repositories;

import com.globalbank.entities.Branch;
import java.util.List;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

public interface BranchRepository extends GraphSearchRepository<Branch> {
  @Override
  default String nodeLabel() {
    return "Branch";
  }

  @Override
  @Query(
      """
    MATCH (n:`Branch`)
    WHERE
      toLower(toString(n.`name`)) CONTAINS toLower($query)
       OR toLower(toString(n.`branchCode`)) CONTAINS toLower($query)
       OR toLower(toString(n.`phone`)) CONTAINS toLower($query)
       OR toLower(toString(n.`openingHours`)) CONTAINS toLower($query)
    RETURN n LIMIT $limit
    """)
  List<Branch> search(@Param("query") String query, @Param("limit") int limit);
}
