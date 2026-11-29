package com.app.banking_management.exception;

public class TransactionNotFoundException extends RuntimeException{
    public TransactionNotFoundException(String msg){
        super(msg);
    }
}
