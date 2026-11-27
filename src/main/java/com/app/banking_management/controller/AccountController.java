package com.app.banking_management.controller;

import com.app.banking_management.entity.Account;
import com.app.banking_management.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private AccountService accService;

    public AccountController(AccountService accService) {
        this.accService = accService;
    }
    @PostMapping("/SaveAccount")
    public ResponseEntity<Account> saveAccount(@RequestBody Account acc){
            Account account= accService.saveAccount(acc);
            return ResponseEntity.status(HttpStatus.OK).body(account);
    }
    @GetMapping("/getUser/{id}")
    public ResponseEntity<Account> getUser(@PathVariable  long id){
        Account account=accService.getUser(id);
        return ResponseEntity.status(HttpStatus.OK).body(account);
    }
    @GetMapping("/findall")
    public ResponseEntity<List<Account>> findAll(@RequestParam int pageno,@RequestParam int pagesize){
        List<Account> acc=accService.findAll(pageno,pagesize);
        return ResponseEntity.status(HttpStatus.OK).body(acc);
    }
    @PutMapping("/updateAccount/{id}")
    public ResponseEntity<String> updateAccount(@PathVariable long id,@RequestBody Account acc){
        String exacc= accService.updateAccount(id,acc);
        return ResponseEntity.status(HttpStatus.OK).body(exacc);
    }
    @GetMapping("/type")
    public ResponseEntity<List<Account>> getAccType(@RequestParam  String type){
        List<Account> a=accService.getByAccount(type);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(a);
    }

}
