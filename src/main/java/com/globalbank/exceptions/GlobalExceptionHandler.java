package com.globalbank.exceptions;

import jakarta.validation.ConstraintViolationException;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
  @ExceptionHandler(NotFoundException.class)
  public ProblemDetail notFound(NotFoundException error) {
    ProblemDetail problem =
        ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, error.getMessage());
    problem.setTitle("Resource Not Found");
    return problem;
  }

  @ExceptionHandler(ConstraintViolationException.class)
  public ProblemDetail invalid(ConstraintViolationException error) {
    ProblemDetail problem =
        ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Validation failed for request.");
    problem.setTitle("Validation Error");
    Map<String, String> errors = new LinkedHashMap<>();
    error
        .getConstraintViolations()
        .forEach(v -> errors.put(v.getPropertyPath().toString(), v.getMessage()));
    problem.setProperty("fieldErrors", errors);
    return problem;
  }

  @Override
  protected ResponseEntity<Object> handleMethodArgumentNotValid(
      MethodArgumentNotValidException error,
      HttpHeaders headers,
      HttpStatusCode status,
      WebRequest request) {
    ProblemDetail problem =
        ProblemDetail.forStatusAndDetail(status, "Validation failed for request.");
    problem.setTitle("Validation Error");
    Map<String, String> errors = new LinkedHashMap<>();
    error
        .getBindingResult()
        .getFieldErrors()
        .forEach(e -> errors.put(e.getField(), e.getDefaultMessage()));
    problem.setProperty("fieldErrors", errors);
    return createResponseEntity(problem, headers, status, request);
  }
}
