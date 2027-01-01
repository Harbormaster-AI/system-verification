package com.globalbank;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.interceptor.KeyGenerator;
import org.springframework.context.annotation.Bean;
import java.util.Arrays;

@SpringBootApplication
@EnableCaching
public class Application {
  public static void main(String[] args) { SpringApplication.run(Application.class, args); }
  @Bean KeyGenerator cacheKeyGenerator() {
    return (target, method, args) -> target.getClass().getSimpleName() + ":" + Arrays.deepToString(args);
  }
}
