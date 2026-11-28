package com.app.banking_management.exception;

public class LoanNotFoundException extends  RuntimeException{
    public LoanNotFoundException (String msg){
        super(msg);
    }
}
