package com.app.banking_management.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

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
}
