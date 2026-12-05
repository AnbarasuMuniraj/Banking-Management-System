
package com.app.banking_management.controller;

import com.app.banking_management.entity.Loan;
import com.app.banking_management.service.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class LoanController {

    @Autowired
    private LoanService loanService;

    @PostMapping("/saveLoan")
    public ResponseEntity<Loan> saveLoan(
            @RequestBody Loan loan,
            Authentication authentication) {

        Loan loa = loanService.saveLoan(loan, authentication.getName());

        return ResponseEntity.status(HttpStatus.CREATED).body(loa);
    }

    @GetMapping("/my-loans")
    public ResponseEntity<List<Loan>> getMyLoans(
            Authentication authentication) {

        List<Loan> loans = loanService.findLoansByEmail(
                authentication.getName());

        return ResponseEntity.ok(loans);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/findByid/{id}")
    public ResponseEntity<Loan> findLoanById(@PathVariable Long id) {

        Loan loan1 = loanService.findLoan(id);

        return ResponseEntity.ok(loan1);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/findAll")
    public ResponseEntity<List<Loan>> findAll(
            @RequestParam int pageno,
            @RequestParam int pageSize) {

        List<Loan> loans = loanService.findAllLoan(pageno, pageSize);

        return ResponseEntity.ok(loans);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/updateLoan/{id}")
    public ResponseEntity<String> updateLoan(
            @PathVariable long id,
            @RequestBody Loan loan) {

        String loan2 = loanService.updateLoan(id, loan);

        return ResponseEntity.ok(loan2);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/deleteLoan/{id}")
    public ResponseEntity<String> deleteLoan(@PathVariable long id) {

        String loan3 = loanService.deleteLoan(id);

        return ResponseEntity.ok(loan3);
    }
}
