package com.globalbank.exception;

public class AccessDeniedException extends RuntimeException {
  public AccessDeniedException() {
    super("Operation disabled");
  }
}
