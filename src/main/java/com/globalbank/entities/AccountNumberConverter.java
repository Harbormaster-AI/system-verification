package com.globalbank.entities;

import java.util.LinkedHashMap;
import java.util.Map;
import org.neo4j.driver.Value;
import org.neo4j.driver.Values;
import org.springframework.data.neo4j.core.convert.Neo4jConversionService;
import org.springframework.data.neo4j.core.convert.Neo4jPersistentPropertyToMapConverter;

public class AccountNumberConverter
    implements Neo4jPersistentPropertyToMapConverter<String, AccountNumber> {
  @Override
  public Map<String, Value> decompose(AccountNumber value, Neo4jConversionService conversion) {
    Map<String, Value> data = new LinkedHashMap<>();
    if (value == null) return data;
    if (value.getValue() != null) data.put("value", Values.value(value.getValue()));
    return data;
  }

  @Override
  public AccountNumber compose(Map<String, Value> data, Neo4jConversionService conversion) {
    if (data == null || data.isEmpty()) return null;
    AccountNumber value = new AccountNumber();
    if (data.get("value") != null && !data.get("value").isNull())
      value.setValue(data.get("value").asString());
    return value;
  }
}
