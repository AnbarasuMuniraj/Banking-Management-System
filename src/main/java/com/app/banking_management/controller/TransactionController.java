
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

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping
    public ResponseEntity<Transaction> saveTransaction(
            @RequestBody Transaction trans,
            Authentication authentication) {

        Transaction saved = transactionService.seveTrans(
                trans, authentication.getName());

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<List<Transaction>> findAll() {

        List<Transaction> transactions = transactionService.findAll();

        return ResponseEntity.ok(transactions);
    }

    @GetMapping("/my-transactions")
    public ResponseEntity<List<Transaction>> getMyTransactions(
            Authentication authentication) {

        List<Transaction> transactions =
                transactionService.findByUserEmail(authentication.getName());

        return ResponseEntity.ok(transactions);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<Transaction> findById(@PathVariable long id) {

        Transaction transaction = transactionService.findById(id);

        return ResponseEntity.ok(transaction);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<String> updateTransaction(
            @PathVariable long id,
            @RequestBody Transaction trans) {

        String message = transactionService.updateTransaction(id, trans);

        return ResponseEntity.ok(message);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTransaction(@PathVariable long id) {

        String message = transactionService.deleteTransaction(id);

        return ResponseEntity.ok(message);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/page")
    public ResponseEntity<Page<Transaction>> findAll(
            @RequestParam int pageNo,
            @RequestParam int pageSize) {

        Page<Transaction> transactions =
                transactionService.findAll(pageNo, pageSize);

        return ResponseEntity.ok(transactions);
    }
}
