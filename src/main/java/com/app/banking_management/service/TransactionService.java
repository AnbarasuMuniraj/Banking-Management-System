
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

import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactioRepoository transRepo;

    @Autowired
    private AccountRepository accRepo;

    public Transaction seveTrans(Transaction trans, String email) {

        Long acc_id = trans.getAccount().getId();

        Account acc = accRepo.findById(acc_id)
                .orElseThrow(() ->
                        new AccountNotFoundException("Account not found"));

        if (!acc.getUser().getEmail().equals(email)) {
            throw new AccessDeniedException(
                    "You cannot create a transaction for another user's account");
        }

        trans.setAccount(acc);

        return transRepo.save(trans);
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
