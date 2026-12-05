
package com.app.banking_management.repository;

import com.app.banking_management.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoanRepoository extends JpaRepository<Loan, Long> {

    List<Loan> findByUser_Email(String email);
}
