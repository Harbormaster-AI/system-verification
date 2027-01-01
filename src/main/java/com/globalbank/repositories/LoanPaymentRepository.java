package com.globalbank.repositories;

import com.globalbank.entities.LoanPayment;
import java.util.List;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

public interface LoanPaymentRepository extends GraphSearchRepository<LoanPayment> {
  @Override
  default String nodeLabel() {
    return "LoanPayment";
  }

  @Override
  @Query(
      """
    MATCH (n:`LoanPayment`)
    WHERE
      toLower(toString(n.`paymentReference`)) CONTAINS toLower($query)
    RETURN n LIMIT $limit
    """)
  List<LoanPayment> search(@Param("query") String query, @Param("limit") int limit);
}
