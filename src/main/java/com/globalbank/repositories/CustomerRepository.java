package com.globalbank.repositories;

import com.globalbank.entities.Customer;
import java.util.List;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

public interface CustomerRepository extends GraphSearchRepository<Customer> {
  @Override
  default String nodeLabel() {
    return "Customer";
  }

  @Override
  @Query(
      """
    MATCH (n:`Customer`)
    WHERE
      toLower(toString(n.`firstName`)) CONTAINS toLower($query)
       OR toLower(toString(n.`lastName`)) CONTAINS toLower($query)
       OR toLower(toString(n.`legalName`)) CONTAINS toLower($query)
       OR toLower(toString(n.`taxId`)) CONTAINS toLower($query)
       OR toLower(toString(n.`email`)) CONTAINS toLower($query)
       OR toLower(toString(n.`phone`)) CONTAINS toLower($query)
    RETURN n LIMIT $limit
    """)
  List<Customer> search(@Param("query") String query, @Param("limit") int limit);
}
