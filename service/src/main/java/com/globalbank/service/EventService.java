package com.globalbank.service;

import com.globalbank.EventCatalog;
import com.globalbank.lib.KafkaClient;
import java.util.*;
import org.apache.avro.Schema;
import org.apache.avro.generic.GenericData;
import org.apache.avro.generic.GenericRecord;
import org.springframework.stereotype.Service;

@Service
public class EventService {
  private final EventCatalog catalog;
  private final KafkaClient kafka;

  public EventService(EventCatalog catalog, KafkaClient kafka) {
    this.catalog = catalog;
    this.kafka = kafka;
  }

  public void process(String key, GenericRecord command) {
    if (key == null || key.isBlank()) throw new IllegalArgumentException("key is required");
    if (command == null) throw new IllegalArgumentException("command is required");
    for (String field : catalog.requiredFields())
      if (command.get(field) == null) throw new IllegalArgumentException(field + " is required");
    GenericRecord event = new GenericData.Record(catalog.eventSchema());
    for (Schema.Field field : catalog.eventSchema().getFields()) {
      if (command.getSchema().getField(field.name()) != null)
        event.put(field.name(), convert(command.get(field.name()), field.schema()));
    }
    kafka.send(key, event);
  }

  public GenericRecord fromRequest(Map<String, Object> payload) {
    if (payload == null) throw new IllegalArgumentException("payload is required");
    for (String field : catalog.requiredFields())
      if (payload.get(field) == null) throw new IllegalArgumentException(field + " is required");
    return (GenericRecord) convert(payload, catalog.commandSchema());
  }

  private Object convert(Object value, Schema schema) {
    if (value == null) return null;
    if (schema.getType() == Schema.Type.UNION) {
      for (Schema option : schema.getTypes())
        if (option.getType() != Schema.Type.NULL) return convert(value, option);
      return null;
    }
    if (schema.getType() == Schema.Type.RECORD) {
      GenericRecord record = new GenericData.Record(schema);
      for (Schema.Field field : schema.getFields()) {
        Object member =
            value instanceof GenericRecord source
                ? source.get(field.name())
                : value instanceof Map<?, ?> map ? map.get(field.name()) : null;
        record.put(field.name(), convert(member, field.schema()));
      }
      return record;
    }
    if (schema.getType() == Schema.Type.STRING) return value.toString();
    if (schema.getType() == Schema.Type.INT && value instanceof Number number)
      return number.intValue();
    if (schema.getType() == Schema.Type.LONG && value instanceof Number number)
      return number.longValue();
    if (schema.getType() == Schema.Type.DOUBLE && value instanceof Number number)
      return number.doubleValue();
    if (schema.getType() == Schema.Type.BOOLEAN && value instanceof Boolean bool) return bool;
    throw new IllegalArgumentException("Unsupported value for " + schema.getType());
  }
}
