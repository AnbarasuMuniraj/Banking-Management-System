package com.app.banking_management.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(UserNotFoundException.class)

  public ResponseEntity<String> handleUserNotFoundException(UserNotFoundException ex){
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());

  }
  @ExceptionHandler(AccountNotFoundException.class)
    public ResponseEntity<String> handleAccountFoundException(AccountNotFoundException ex){
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
  }

  @ExceptionHandler(LoanNotFoundException.class)
  public ResponseEntity<String> handleLoanNotFoundException(LoanNotFoundException ex){
    return  ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
  }
  @ExceptionHandler(TransactionNotFoundException.class)
  public ResponseEntity<String> handleTransactionNotFoundException(TransactionNotFoundException ex){
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
  }
  @ExceptionHandler(FundTransferException.class)
  public ResponseEntity<Map<String, Object>> handleFundTransferException(
          FundTransferException ex) {

    Map<String, Object> response = new HashMap<>();

    response.put("timestamp", LocalDateTime.now());
    response.put("status", HttpStatus.BAD_REQUEST.value());
    response.put("error", "Fund Transfer Failed");
    response.put("message", ex.getMessage());

    return new ResponseEntity<>(
            response,
            HttpStatus.BAD_REQUEST
    );

  }
  @ExceptionHandler(BeneficiaryNotFoundException.class)
  public ResponseEntity<String> handleBeneficiaryNotFoundException(
          BeneficiaryNotFoundException ex) {

    return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(ex.getMessage());
  }
}
