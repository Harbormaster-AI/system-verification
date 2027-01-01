package com.globalbank.repositories;

import com.globalbank.entities.KycProfile;
import java.util.List;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

public interface KycProfileRepository extends GraphSearchRepository<KycProfile> {
  @Override
  default String nodeLabel() {
    return "KycProfile";
  }

  @Override
  @Query(
      """
    MATCH (n:`KycProfile`)
    WHERE
      toLower(toString(n.`profileId`)) CONTAINS toLower($query)
    RETURN n LIMIT $limit
    """)
  List<KycProfile> search(@Param("query") String query, @Param("limit") int limit);
}
