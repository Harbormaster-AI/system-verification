package com.globalbank;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

import com.globalbank.lib.KafkaClient;
import com.globalbank.service.EventService;
import java.util.*;
import org.apache.avro.Schema;
import org.apache.avro.generic.GenericData;
import org.apache.avro.generic.GenericRecord;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

class EventServiceTest {
  @Test
  void mapsCommandToEventAndPreservesKey() {
    KafkaOptions options = new KafkaOptions();
    EventCatalog catalog = new EventCatalog(options);
    KafkaClient kafka = mock(KafkaClient.class);
    EventService service = new EventService(catalog, kafka);
    GenericRecord command = new GenericData.Record(catalog.commandSchema());
    for (Schema.Field field : catalog.commandSchema().getFields())
      command.put(field.name(), sample(field.schema()));
    service.process("key-1", command);
    ArgumentCaptor<GenericRecord> event = ArgumentCaptor.forClass(GenericRecord.class);
    verify(kafka).send(eq("key-1"), event.capture());
    assertThat(event.getValue().getSchema()).isEqualTo(catalog.eventSchema());
    for (Schema.Field field : catalog.eventSchema().getFields())
      assertEquivalent(command.get(field.name()), event.getValue().get(field.name()));
  }

  private void assertEquivalent(Object expected, Object actual) {
    if (expected instanceof GenericRecord left && actual instanceof GenericRecord right) {
      for (Schema.Field field : left.getSchema().getFields())
        assertEquivalent(left.get(field.name()), right.get(field.name()));
    } else assertThat(actual).isEqualTo(expected);
  }

  private Object sample(Schema schema) {
    if (schema.getType() == Schema.Type.UNION)
      return sample(
          schema.getTypes().stream()
              .filter(s -> s.getType() != Schema.Type.NULL)
              .findFirst()
              .orElseThrow());
    if (schema.getType() == Schema.Type.RECORD) {
      GenericRecord record = new GenericData.Record(schema);
      for (Schema.Field field : schema.getFields())
        record.put(field.name(), sample(field.schema()));
      return record;
    }
    return switch (schema.getType()) {
      case STRING -> "sample";
      case INT -> 1;
      case LONG -> 1L;
      case DOUBLE -> 1.0;
      case BOOLEAN -> true;
      default -> null;
    };
  }
}
