
package com.app.banking_management.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(UserNotFoundException.class)
  public ResponseEntity<Map<String, Object>> handleUserNotFoundException(
          UserNotFoundException ex) {
    return createErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND);
  }

  @ExceptionHandler(AccountNotFoundException.class)
  public ResponseEntity<Map<String, Object>> handleAccountNotFoundException(
          AccountNotFoundException ex) {
    return createErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND);
  }

  @ExceptionHandler(LoanNotFoundException.class)
  public ResponseEntity<Map<String, Object>> handleLoanNotFoundException(
          LoanNotFoundException ex) {
    return createErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND);
  }

  @ExceptionHandler(TransactionNotFoundException.class)
  public ResponseEntity<Map<String, Object>> handleTransactionNotFoundException(
          TransactionNotFoundException ex) {
    return createErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND);
  }

  @ExceptionHandler(BeneficiaryNotFoundException.class)
  public ResponseEntity<Map<String, Object>> handleBeneficiaryNotFoundException(
          BeneficiaryNotFoundException ex) {
    return createErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND);
  }

  @ExceptionHandler(FundTransferException.class)
  public ResponseEntity<Map<String, Object>> handleFundTransferException(
          FundTransferException ex) {
    return createErrorResponse(ex.getMessage(), HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler(AccessDeniedException.class)
  public ResponseEntity<Map<String, Object>> handleAccessDeniedException(
          AccessDeniedException ex) {
    return createErrorResponse("Access Denied", HttpStatus.FORBIDDEN);
  }

  private ResponseEntity<Map<String, Object>> createErrorResponse(
          String message, HttpStatus status) {

    Map<String, Object> response = new HashMap<>();

    response.put("timestamp", LocalDateTime.now());
    response.put("status", status.value());
    response.put("error", status.getReasonPhrase());
    response.put("message", message);

    return ResponseEntity.status(status).body(response);
  }
}
