package com.globalbank.repositories;

import com.globalbank.entities.PaymentCard;
import java.util.List;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;

public interface PaymentCardRepository extends GraphSearchRepository<PaymentCard> {
  @Override
  default String nodeLabel() {
    return "PaymentCard";
  }

  @Override
  @Query(
      """
    MATCH (n:`PaymentCard`)
    WHERE
      toLower(toString(n.`embossedName`)) CONTAINS toLower($query)
    RETURN n LIMIT $limit
    """)
  List<PaymentCard> search(@Param("query") String query, @Param("limit") int limit);
}
