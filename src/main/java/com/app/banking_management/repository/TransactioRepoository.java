package com.app.banking_management.repository;

import com.app.banking_management.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransactioRepoository extends JpaRepository<Transaction,Long> {
}
