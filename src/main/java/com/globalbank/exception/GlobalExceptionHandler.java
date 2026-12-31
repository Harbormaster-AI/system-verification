package com.globalbank.exception;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class GlobalExceptionHandler {
  @ExceptionHandler(ResourceNotFoundException.class)
  public ResponseEntity<Object> missing(ResourceNotFoundException ex, WebRequest request) {
    return response(ex.getMessage(), HttpStatus.NOT_FOUND, request);
  }

  @ExceptionHandler(AccessDeniedException.class)
  public ResponseEntity<Object> denied(AccessDeniedException ex, WebRequest request) {
    return response(ex.getMessage(), HttpStatus.FORBIDDEN, request);
  }

  @ExceptionHandler(IllegalArgumentException.class)
  public ResponseEntity<Object> invalid(IllegalArgumentException ex, WebRequest request) {
    return response(ex.getMessage(), HttpStatus.BAD_REQUEST, request);
  }

  @ExceptionHandler(HttpMessageNotReadableException.class)
  public ResponseEntity<Object> unreadable(HttpMessageNotReadableException ex, WebRequest request) {
    return response("Invalid request body", HttpStatus.BAD_REQUEST, request);
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<Object> validation(MethodArgumentNotValidException ex, WebRequest request) {
    String message =
        ex.getBindingResult().getFieldErrors().stream()
            .map(error -> error.getDefaultMessage())
            .collect(Collectors.joining(", "));
    return response(message, HttpStatus.BAD_REQUEST, request);
  }

  private ResponseEntity<Object> response(String message, HttpStatus status, WebRequest request) {
    Map<String, Object> body = new LinkedHashMap<>();
    body.put("timestamp", LocalDateTime.now());
    body.put("status", status.value());
    body.put("error", status.getReasonPhrase());
    body.put("message", message);
    body.put("path", request.getDescription(false).replace("uri=", ""));
    return new ResponseEntity<>(body, status);
  }
}
