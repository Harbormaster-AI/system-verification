package com.globalbank.repositories;

import com.globalbank.entities.ThirdPartyProvider;
import java.util.List;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

public interface ThirdPartyProviderRepository extends GraphSearchRepository<ThirdPartyProvider> {
  @Override
  default String nodeLabel() {
    return "ThirdPartyProvider";
  }

  @Override
  @Query(
      """
    MATCH (n:`ThirdPartyProvider`)
    WHERE
      toLower(toString(n.`name`)) CONTAINS toLower($query)
       OR toLower(toString(n.`registrationId`)) CONTAINS toLower($query)
       OR toLower(toString(n.`website`)) CONTAINS toLower($query)
    RETURN n LIMIT $limit
    """)
  List<ThirdPartyProvider> search(@Param("query") String query, @Param("limit") int limit);
}
