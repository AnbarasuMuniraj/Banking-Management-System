package com.app.banking_management.repository;

import com.app.banking_management.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactioRepoository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByAccount_User_Email(String email);
}