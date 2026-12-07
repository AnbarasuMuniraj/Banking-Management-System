
package com.app.banking_management.service;

import com.app.banking_management.entity.Account;
import com.app.banking_management.entity.User;
import com.app.banking_management.exception.AccountNotFoundException;
import com.app.banking_management.exception.UserNotFoundException;
import com.app.banking_management.repository.AccountRepository;
import com.app.banking_management.repository.UserRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class AccountService {

    private final AccountRepository accrepo;
    private final UserRepository userRepo;

    public AccountService(AccountRepository accrepo, UserRepository userRepo) {
        this.accrepo = accrepo;
        this.userRepo = userRepo;
    }

    public Account saveAccount(Account acc, String email) {

        User user = userRepo.findByEmail(email)
                .orElseThrow(() ->
                        new UserNotFoundException("User not found"));

        acc.setUser(user);
        acc.setBalance(BigDecimal.ZERO);

        return accrepo.save(acc);
    }

    public Account getUser(long id, String email, boolean isAdmin) {

        Account account = accrepo.findById(id)
                .orElseThrow(() ->
                        new AccountNotFoundException("Account not found"));

        if (!isAdmin && !account.getUser().getEmail().equals(email)) {
            throw new AccessDeniedException(
                    "You are not allowed to access this account");
        }

        return account;
    }

    public List<Account> findAll(int pageno, int pagesize) {

        Pageable pageable = PageRequest.of(pageno, pagesize);

        return accrepo.findAll(pageable).getContent();
    }

    public String updateAccount(long id, Account acc) {

        Account exaccount = accrepo.findById(id)
                .orElseThrow(() ->
                        new AccountNotFoundException("Account is not available"));

        exaccount.setAccType(acc.getAccType());
        exaccount.setAccountnumber(acc.getAccountnumber());

        accrepo.save(exaccount);

        return "Account updated successfully";
    }

    public List<Account> getByAccount(String type) {

        return accrepo.getAccType(type);
    }

    public List<Account> findAccountsByEmail(
            String email, int pageno, int pagesize) {

        Pageable pageable = PageRequest.of(pageno, pagesize);

        return accrepo.findByUser_Email(email, pageable).getContent();
    }
}
