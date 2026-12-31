package com.globalbank.config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import de.bwaldvogel.mongo.MongoServer;
import de.bwaldvogel.mongo.backend.memory.MemoryBackend;
import de.bwaldvogel.mongo.bson.Document;
import io.netty.channel.Channel;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConditionalOnProperty(name = "service.mongoEmbedded", havingValue = "true")
public class EmbeddedMongoConfiguration {
  @Bean(destroyMethod = "shutdownNow")
  public MongoServer embeddedMongoServer() {
    MongoServer server =
        new MongoServer(
            new MemoryBackend() {
              @Override
              public Document handleCommand(
                  Channel channel, String database, String command, Document query) {
                if (!"hello".equalsIgnoreCase(command))
                  return super.handleCommand(channel, database, command, query);
                // The wire server supports ismaster; modern drivers send hello instead.
                Document legacy = query.clone();
                legacy.remove("hello");
                legacy.put("ismaster", 1);
                return super.handleCommand(channel, database, "ismaster", legacy)
                    .append("isWritablePrimary", true)
                    .append("helloOk", true);
              }
            });
    server.bind();
    return server;
  }

  @Bean(destroyMethod = "close")
  public MongoClient mongoClient(MongoServer server) {
    return MongoClients.create("mongodb://localhost:" + server.getLocalAddress().getPort());
  }
}
