package com.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.dto.ApiError;

@RestControllerAdvice
public class CustomeExceptionHandler {
  Logger log = LoggerFactory.getLogger(CustomeExceptionHandler.class);

  private ApiError buildError(String message, HttpStatus status) {
    return ApiError.builder()
        .status(status.value())
        .message(message)
        .timestamp(LocalDateTime.now())
        .build();
  }

  @ExceptionHandler(CustomRunTimeException.class)
  public ResponseEntity<ApiError> handleCustomRunTimeException(CustomRunTimeException e) {
    log.info("CustomRunTimeException -> :{} ", e.getMessage());
    ApiError error = buildError(e.getMessage(), HttpStatus.NOT_ACCEPTABLE);
    return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body(error);
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ApiError> handleValidationException(MethodArgumentNotValidException e) {
    log.info("MethodArgumentNotValidException -> :{} ", e.getMessage());
    Map<String, String> errors = new HashMap<>();
    e.getBindingResult().getFieldErrors().forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));
    StringBuilder builder = new StringBuilder();
    for (Map.Entry<String, String> map : errors.entrySet()) {
      if (97 > map.getValue().charAt(0) && !builder.isEmpty())
        builder.append(", ");
      builder.append(map.getKey() + " " + map.getValue());
    }
    ApiError error = buildError(builder.toString(), HttpStatus.BAD_REQUEST);
    return ResponseEntity.badRequest().body(error);
  }

  @ExceptionHandler(BadCredentialsException.class)
  public ResponseEntity<ApiError> handleBadCredentialsException(BadCredentialsException e) {
    log.info("BadCredentialsException -> :{} ", e.getMessage());
    ApiError error = buildError(e.getMessage(), HttpStatus.BAD_REQUEST);
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
  }
  
  @ExceptionHandler(Exception.class)
  public ResponseEntity<ApiError> handleException(Exception ex) {
    log.error("Unexpected error", ex);
    ApiError error = buildError("Something went wrong. Please try again later.", HttpStatus.INTERNAL_SERVER_ERROR);
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
  }

}
