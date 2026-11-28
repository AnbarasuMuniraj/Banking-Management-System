package com.app.banking_management.repository;

import com.app.banking_management.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoanRepoository extends JpaRepository<Loan,Long> {
}
