
package com.app.banking_management.service;

import com.app.banking_management.entity.Account;
import com.app.banking_management.entity.Transaction;
import com.app.banking_management.exception.AccountNotFoundException;
import com.app.banking_management.exception.TransactionNotFoundException;
import com.app.banking_management.repository.AccountRepository;
import com.app.banking_management.repository.TransactioRepoository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactioRepoository transRepo;

    @Autowired
    private AccountRepository accRepo;

    @Transactional
    public Transaction deposit(long accountId, BigDecimal amount, String email) {

        validateAmount(amount);

        Account acc = getOwnedAccount(accountId, email);

        if (acc.getBalance() == null) {
            throw new RuntimeException("Account balance is unavailable");
        }

        acc.setBalance(acc.getBalance().add(amount));
        accRepo.save(acc);

        return saveTransaction(acc, amount, "DEPOSIT");
    }

    @Transactional
    public Transaction withdraw(long accountId, BigDecimal amount, String email) {

        validateAmount(amount);

        Account acc = getOwnedAccount(accountId, email);

        if (acc.getBalance() == null ||
                acc.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient balance");
        }

        acc.setBalance(acc.getBalance().subtract(amount));
        accRepo.save(acc);

        return saveTransaction(acc, amount, "WITHDRAW");
    }

    private Account getOwnedAccount(long accountId, String email) {

        Account acc = accRepo.findById(accountId)
                .orElseThrow(() ->
                        new AccountNotFoundException("Account not found"));

        if (!acc.getUser().getEmail().equals(email)) {
            throw new AccessDeniedException(
                    "You cannot access another user's account");
        }

        return acc;
    }

    private void validateAmount(BigDecimal amount) {

        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Amount must be greater than zero");
        }
    }

    private Transaction saveTransaction(
            Account acc, BigDecimal amount, String type) {

        Transaction trans = new Transaction();
        trans.setAccount(acc);
        trans.setAmount(amount);
        trans.setTransType(type);

        return transRepo.save(trans);
    }

    public Transaction seveTrans(Transaction trans, String email) {

        if (trans.getAccount() == null) {
            throw new RuntimeException("Account ID is required");
        }
        String type = trans.getTransType();

        if ("DEPOSIT".equalsIgnoreCase(type)) {
            return deposit(trans.getAccount().getId(), trans.getAmount(), email);
        }

        if ("WITHDRAW".equalsIgnoreCase(type) ||
                "WITHDRAWAL".equalsIgnoreCase(type)) {
            return withdraw(trans.getAccount().getId(), trans.getAmount(), email);
        }

        throw new RuntimeException(
                "Only DEPOSIT and WITHDRAW transactions are allowed");
    }

    public List<Transaction> findAll() {
        return transRepo.findAll();
    }

    public List<Transaction> findByUserEmail(String email) {
        return transRepo.findByAccount_User_Email(email);
    }

    public Transaction findById(long id) {
        return transRepo.findById(id)
                .orElseThrow(() ->
                        new TransactionNotFoundException("Transaction not found"));
    }

    public String updateTransaction(long id, Transaction trans) {

        Transaction existing = transRepo.findById(id)
                .orElseThrow(() ->
                        new TransactionNotFoundException("Transaction not found"));

        existing.setAmount(trans.getAmount());
        existing.setTransType(trans.getTransType());

        transRepo.save(existing);

        return "Transaction updated";
    }

    public String deleteTransaction(long id) {

        Transaction existing = transRepo.findById(id)
                .orElseThrow(() ->
                        new TransactionNotFoundException("Transaction not found"));

        transRepo.delete(existing);

        return "Transaction deleted";
    }

    public Page<Transaction> findAll(int pageNo, int pageSize) {

        Pageable pageable = PageRequest.of(pageNo, pageSize);

        return transRepo.findAll(pageable);
    }
}
