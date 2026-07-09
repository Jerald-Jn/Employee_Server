package com.exception;

public class CustomRunTimeException extends RuntimeException {

  CustomRunTimeException(Exception ex, String message) {
    super(message, ex);
  }

  public CustomRunTimeException(String message) {
    super(message);
  }
}
