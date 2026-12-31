package com.globalbank.dtos;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import org.springframework.core.convert.support.DefaultConversionService;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class DomainPayload {
  private final Map<String, Object> values = new HashMap<>();

  public DomainPayload() {}

  @JsonAnySetter
  public void add(String key, Object value) {
    values.put(key, value);
  }

  public void apply(Object target) {
    apply(values, target);
  }

  private static void apply(Map<String, Object> data, Object target) {
    for (var entry : data.entrySet()) {
      String name = entry.getKey();
      if (name.equals("id"))
        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST, "Technical identifier is not writable");
      try {
        Field field = target.getClass().getDeclaredField(name);
        if (field.isAnnotationPresent(com.fasterxml.jackson.annotation.JsonIgnore.class)) continue;
        String suffix = Character.toUpperCase(name.charAt(0)) + name.substring(1);
        Method setter = target.getClass().getMethod("set" + suffix, field.getType());
        if (field.isAnnotationPresent(com.fasterxml.jackson.annotation.JsonProperty.class)) {
          var property = field.getAnnotation(com.fasterxml.jackson.annotation.JsonProperty.class);
          if (property.access() == com.fasterxml.jackson.annotation.JsonProperty.Access.READ_ONLY)
            continue;
        }
        Object value = entry.getValue();
        if (value instanceof Map<?, ?> map) {
          if (!field.getType().isAnnotationPresent(jakarta.persistence.Embeddable.class)) continue;
          Map<String, Object> children = new HashMap<>();
          for (var child : map.entrySet())
            if (child.getKey() instanceof String key) children.put(key, child.getValue());
          Object nested = field.getType().getConstructor().newInstance();
          apply(children, nested);
          value = nested;
        } else if (value != null && !field.getType().isInstance(value)) {
          value = DefaultConversionService.getSharedInstance().convert(value, field.getType());
        }
        setter.invoke(target, value);
      } catch (NoSuchFieldException | NoSuchMethodException e) {
        continue;
      } catch (ReflectiveOperationException e) {
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid field: " + name, e);
      }
    }
  }
}
