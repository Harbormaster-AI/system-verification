package com.globalbank.entities;

import java.util.LinkedHashMap;
import java.util.Map;
import org.neo4j.driver.Value;
import org.neo4j.driver.Values;
import org.springframework.data.neo4j.core.convert.Neo4jConversionService;
import org.springframework.data.neo4j.core.convert.Neo4jPersistentPropertyToMapConverter;

public class MoneyConverter implements Neo4jPersistentPropertyToMapConverter<String, Money> {
  @Override
  public Map<String, Value> decompose(Money value, Neo4jConversionService conversion) {
    Map<String, Value> data = new LinkedHashMap<>();
    if (value == null) return data;
    if (value.getAmount() != null) data.put("amount", Values.value(value.getAmount()));
    if (value.getCurrency() != null) data.put("currency", Values.value(value.getCurrency()));
    return data;
  }

  @Override
  public Money compose(Map<String, Value> data, Neo4jConversionService conversion) {
    if (data == null || data.isEmpty()) return null;
    Money value = new Money();
    if (data.get("amount") != null && !data.get("amount").isNull())
      value.setAmount(data.get("amount").asString());
    if (data.get("currency") != null && !data.get("currency").isNull())
      value.setCurrency(data.get("currency").asString());
    return value;
  }
}
