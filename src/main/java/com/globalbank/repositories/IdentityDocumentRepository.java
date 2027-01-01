package com.globalbank.repositories;

import com.globalbank.entities.IdentityDocument;
import java.util.List;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

public interface IdentityDocumentRepository extends GraphSearchRepository<IdentityDocument> {
  @Override
  default String nodeLabel() {
    return "IdentityDocument";
  }

  @Override
  @Query(
      """
    MATCH (n:`IdentityDocument`)
    WHERE
      toLower(toString(n.`documentNumber`)) CONTAINS toLower($query)
       OR toLower(toString(n.`issuingCountry`)) CONTAINS toLower($query)
    RETURN n LIMIT $limit
    """)
  List<IdentityDocument> search(@Param("query") String query, @Param("limit") int limit);
}
