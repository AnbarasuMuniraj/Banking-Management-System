package com.app.banking_management.controller;

import com.app.banking_management.entity.Transaction;
import com.app.banking_management.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping
    public ResponseEntity<Transaction> saveTransaction(
            @RequestBody Transaction trans) {

        Transaction saved = transactionService.seveTrans(trans);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(saved);
    }

    @GetMapping
    public ResponseEntity<List<Transaction>> findAll() {

        List<Transaction> transactions =
                transactionService.findAll();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(transactions);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Transaction> findById(
            @PathVariable long id) {

        Transaction transaction =
                transactionService.findById(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(transaction);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateTransaction(
            @PathVariable long id,
            @RequestBody Transaction trans) {

        String message =
                transactionService.updateTransaction(id, trans);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(message);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTransaction(
            @PathVariable long id) {

        String message =
                transactionService.deleteTransaction(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(message);
    }

    @GetMapping("/page")
    public ResponseEntity<Page<Transaction>> findAll(
            @RequestParam int pageNo,
            @RequestParam int pageSize) {

        Page<Transaction> transactions =
                transactionService.findAll(pageNo, pageSize);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(transactions);
    }
}