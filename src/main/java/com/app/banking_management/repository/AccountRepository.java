package com.app.banking_management.repository;

import com.app.banking_management.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {

    @Query("select a from Account a where a.accType=:type")
    List<Account> getAccType(@Param("type") String type);

    Page<Account> findByUser_Email(String email, Pageable pageable);
}