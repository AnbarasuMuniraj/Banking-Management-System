package com.app.banking_management.service;

import com.app.banking_management.entity.Account;
import com.app.banking_management.entity.User;
import com.app.banking_management.exception.AccountNotFoundException;
import com.app.banking_management.repository.AccountRepository;
import com.app.banking_management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

@Service
public class AccountService {

    private AccountRepository accrepo;
    private UserRepository userRepo;

    public AccountService(AccountRepository accrepo,UserRepository userRepo) {
        this.accrepo = accrepo;
        this.userRepo=userRepo;
    }

    public Account saveAccount(Account acc){

        Long user_Id=acc.getUser().getId();
        User user=userRepo.findById(user_Id).orElseThrow(()->new RuntimeException("User not Found"));
        acc.setUser(user);
        return accrepo.save(acc);
    }

    public Account getUser(long id){
        Account acc=accrepo.findById(id).orElseThrow(()->new AccountNotFoundException("Account not found"));
        return acc;

    }
  public List<Account> findAll(int pageno, int pagesize){
      Pageable pageable= PageRequest.of(pageno,pagesize);
      return accrepo.findAll(pageable).getContent();
  }

  public String updateAccount(long id,Account acc){
        Account exaccount=accrepo.findById(id).orElseThrow(()->new AccountNotFoundException("account is not available"));
        exaccount.setBalance(acc.getBalance());
      exaccount.setAccType(acc.getAccType());
      exaccount.setAccountnumber(acc.getAccountnumber());
      accrepo.save(exaccount);
      return "account updated";
  }

  public List<Account> getByAccount(String type){
            return accrepo.getAccType(type);

  }

}
