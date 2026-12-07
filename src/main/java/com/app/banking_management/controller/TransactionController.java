
package com.app.banking_management.controller;

import com.app.banking_management.entity.Transaction;
import com.app.banking_management.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping("/deposit")
    public ResponseEntity<Transaction> deposit(
            @RequestParam long accountId,
            @RequestParam BigDecimal amount,
            Authentication authentication) {

        Transaction transaction = transactionService.deposit(
                accountId, amount, authentication.getName());

        return ResponseEntity.status(HttpStatus.CREATED).body(transaction);
    }

    @PostMapping("/withdraw")
    public ResponseEntity<Transaction> withdraw(
            @RequestParam long accountId,
            @RequestParam BigDecimal amount,
            Authentication authentication) {

        Transaction transaction = transactionService.withdraw(
                accountId, amount, authentication.getName());

        return ResponseEntity.status(HttpStatus.CREATED).body(transaction);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<List<Transaction>> findAll() {
        return ResponseEntity.ok(transactionService.findAll());
    }

    @GetMapping("/my-transactions")
    public ResponseEntity<List<Transaction>> getMyTransactions(
            Authentication authentication) {

        return ResponseEntity.ok(
                transactionService.findByUserEmail(authentication.getName()));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<Transaction> findById(@PathVariable long id) {
        return ResponseEntity.ok(transactionService.findById(id));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<String> updateTransaction(
            @PathVariable long id,
            @RequestBody Transaction trans) {

        return ResponseEntity.ok(
                transactionService.updateTransaction(id, trans));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTransaction(@PathVariable long id) {
        return ResponseEntity.ok(transactionService.deleteTransaction(id));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/page")
    public ResponseEntity<Page<Transaction>> findAll(
            @RequestParam int pageNo,
            @RequestParam int pageSize) {

        return ResponseEntity.ok(
                transactionService.findAll(pageNo, pageSize));
    }
}
