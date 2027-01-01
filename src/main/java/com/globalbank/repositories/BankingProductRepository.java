package com.globalbank.repositories;

import com.globalbank.entities.BankingProduct;
import java.util.List;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

public interface BankingProductRepository extends GraphSearchRepository<BankingProduct> {
  @Override
  default String nodeLabel() {
    return "BankingProduct";
  }

  @Override
  @Query(
      """
    MATCH (n:`BankingProduct`)
    WHERE
      toLower(toString(n.`productCode`)) CONTAINS toLower($query)
       OR toLower(toString(n.`name`)) CONTAINS toLower($query)
       OR toLower(toString(n.`description`)) CONTAINS toLower($query)
    RETURN n LIMIT $limit
    """)
  List<BankingProduct> search(@Param("query") String query, @Param("limit") int limit);
}
