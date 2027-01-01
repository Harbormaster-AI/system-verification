package com.globalbank.repositories;

import com.globalbank.entities.ExchangeRate;
import java.util.List;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

public interface ExchangeRateRepository extends GraphSearchRepository<ExchangeRate> {
  @Override
  default String nodeLabel() {
    return "ExchangeRate";
  }

  @Override
  @Query(
      """
    MATCH (n:`ExchangeRate`)
    WHERE
      toLower(toString(n.`baseCurrency`)) CONTAINS toLower($query)
       OR toLower(toString(n.`counterCurrency`)) CONTAINS toLower($query)
       OR toLower(toString(n.`source`)) CONTAINS toLower($query)
    RETURN n LIMIT $limit
    """)
  List<ExchangeRate> search(@Param("query") String query, @Param("limit") int limit);
}
