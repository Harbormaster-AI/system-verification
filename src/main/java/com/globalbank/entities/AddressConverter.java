package com.globalbank.entities;

import java.util.LinkedHashMap;
import java.util.Map;
import org.neo4j.driver.Value;
import org.neo4j.driver.Values;
import org.springframework.data.neo4j.core.convert.Neo4jConversionService;
import org.springframework.data.neo4j.core.convert.Neo4jPersistentPropertyToMapConverter;

public class AddressConverter implements Neo4jPersistentPropertyToMapConverter<String, Address> {
  @Override
  public Map<String, Value> decompose(Address value, Neo4jConversionService conversion) {
    Map<String, Value> data = new LinkedHashMap<>();
    if (value == null) return data;
    if (value.getStreet() != null) data.put("street", Values.value(value.getStreet()));
    if (value.getCity() != null) data.put("city", Values.value(value.getCity()));
    if (value.getState() != null) data.put("state", Values.value(value.getState()));
    if (value.getPostalCode() != null) data.put("postalCode", Values.value(value.getPostalCode()));
    if (value.getCountry() != null) data.put("country", Values.value(value.getCountry()));
    return data;
  }

  @Override
  public Address compose(Map<String, Value> data, Neo4jConversionService conversion) {
    if (data == null || data.isEmpty()) return null;
    Address value = new Address();
    if (data.get("street") != null && !data.get("street").isNull())
      value.setStreet(data.get("street").asString());
    if (data.get("city") != null && !data.get("city").isNull())
      value.setCity(data.get("city").asString());
    if (data.get("state") != null && !data.get("state").isNull())
      value.setState(data.get("state").asString());
    if (data.get("postalCode") != null && !data.get("postalCode").isNull())
      value.setPostalCode(data.get("postalCode").asString());
    if (data.get("country") != null && !data.get("country").isNull())
      value.setCountry(data.get("country").asString());
    return value;
  }
}
