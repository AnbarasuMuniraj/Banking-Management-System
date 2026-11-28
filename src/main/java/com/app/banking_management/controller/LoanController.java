package com.app.banking_management.controller;

import com.app.banking_management.entity.Loan;
import com.app.banking_management.service.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class LoanController {
    @Autowired
    private LoanService loanService;
    @PostMapping("/saveLoan")
    public ResponseEntity<Loan> saveLoan(@RequestBody Loan loan)
    {
      Loan loa =  loanService.saveLoan(loan);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(loa);
    }
    @GetMapping("/findByid/{id}")
    public ResponseEntity<Loan> findLoanById(@PathVariable Long id){
        Loan loan1=loanService.findLoan(id);
        return ResponseEntity.status(HttpStatus.OK).body(loan1);
    }
    @GetMapping("/findAll")
    public  ResponseEntity<List<Loan>> findAll(@RequestParam int pageno,@RequestParam  int pageSize){
        List<Loan> l=loanService.findAllLoan(pageno,pageSize);
        return ResponseEntity.status(HttpStatus.OK).body(l);
    }
    @PutMapping("/updateLoan/{id}")
    public ResponseEntity<String> updateLoan(@PathVariable  long id,@RequestBody Loan loan){
        String loan2=loanService.updateLoan(id,loan);
        return  ResponseEntity.status(HttpStatus.ACCEPTED).body(loan2);
    }
    @DeleteMapping("/deleteLoan/{id}")
    public ResponseEntity<String> deleteLoan(long id){
        String loan3= loanService.deleteLoan(id);
        return ResponseEntity.status(HttpStatus.OK).body(loan3);
    }

}
