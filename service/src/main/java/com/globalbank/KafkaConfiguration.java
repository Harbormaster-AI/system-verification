package com.globalbank;

import io.confluent.kafka.serializers.KafkaAvroDeserializer;
import io.confluent.kafka.serializers.KafkaAvroDeserializerConfig;
import io.confluent.kafka.serializers.KafkaAvroSerializer;
import io.confluent.kafka.serializers.KafkaAvroSerializerConfig;
import java.util.HashMap;
import java.util.Map;
import org.apache.avro.generic.GenericRecord;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.*;
import org.springframework.kafka.support.serializer.ErrorHandlingDeserializer;

@Configuration
@EnableKafka
public class KafkaConfiguration {
  @Bean public ConsumerFactory<String,GenericRecord> consumerFactory(KafkaOptions options) {
    Map<String,Object> config = new HashMap<>();
    config.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, options.getBootstrapServers());
    config.put(ConsumerConfig.GROUP_ID_CONFIG, options.getGroupId());
    config.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, ErrorHandlingDeserializer.class);
    config.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, ErrorHandlingDeserializer.class);
    config.put(ErrorHandlingDeserializer.KEY_DESERIALIZER_CLASS, StringDeserializer.class);
    config.put(ErrorHandlingDeserializer.VALUE_DESERIALIZER_CLASS, KafkaAvroDeserializer.class);
    config.put(KafkaAvroDeserializerConfig.SCHEMA_REGISTRY_URL_CONFIG, options.getSchemaRegistryUrl());
    config.put(KafkaAvroDeserializerConfig.AUTO_REGISTER_SCHEMAS, false);
    config.put(KafkaAvroDeserializerConfig.SPECIFIC_AVRO_READER_CONFIG, true);
    config.put(KafkaAvroDeserializerConfig.VALUE_SUBJECT_NAME_STRATEGY, io.confluent.kafka.serializers.subject.TopicNameStrategy.class);
    return new DefaultKafkaConsumerFactory<>(config);
  }
  @Bean public ConcurrentKafkaListenerContainerFactory<String,GenericRecord> kafkaListenerContainerFactory(ConsumerFactory<String,GenericRecord> factory) {
    var result = new ConcurrentKafkaListenerContainerFactory<String,GenericRecord>();
    result.setConsumerFactory(factory);
    return result;
  }
  @Bean public ProducerFactory<String,GenericRecord> producerFactory(KafkaOptions options) {
    Map<String,Object> config = new HashMap<>();
    config.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, options.getBootstrapServers());
    config.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
    config.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, KafkaAvroSerializer.class);
    config.put(KafkaAvroSerializerConfig.SCHEMA_REGISTRY_URL_CONFIG, options.getSchemaRegistryUrl());
    config.put(KafkaAvroSerializerConfig.AUTO_REGISTER_SCHEMAS, false);
    config.put(KafkaAvroSerializerConfig.VALUE_SUBJECT_NAME_STRATEGY, io.confluent.kafka.serializers.subject.TopicNameStrategy.class);
    return new DefaultKafkaProducerFactory<>(config);
  }
  @Bean public KafkaTemplate<String,GenericRecord> kafkaTemplate(ProducerFactory<String,GenericRecord> factory) { return new KafkaTemplate<>(factory); }
}
