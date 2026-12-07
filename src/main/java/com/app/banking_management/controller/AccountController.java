
package com.app.banking_management.controller;

import com.app.banking_management.entity.Account;
import com.app.banking_management.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accService;

    public AccountController(AccountService accService) {
        this.accService = accService;
    }

    @PostMapping("/SaveAccount")
    public ResponseEntity<Account> saveAccount(
            @RequestBody Account acc,
            Authentication authentication) {

        Account account = accService.saveAccount(
                acc,
                authentication.getName()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(account);
    }

    @GetMapping("/getUser/{id}")
    public ResponseEntity<Account> getUser(
            @PathVariable long id,
            Authentication authentication) {

        boolean isAdmin = authentication.getAuthorities()
                .stream()
                .anyMatch(authority ->
                        authority.getAuthority().equals("ROLE_ADMIN"));

        Account account = accService.getUser(
                id,
                authentication.getName(),
                isAdmin
        );

        return ResponseEntity.ok(account);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/findall")
    public ResponseEntity<List<Account>> findAll(
            @RequestParam(defaultValue = "0") int pageno,
            @RequestParam(defaultValue = "10") int pagesize) {

        List<Account> accounts = accService.findAll(pageno, pagesize);

        return ResponseEntity.ok(accounts);
    }

    @GetMapping("/my-accounts")
    public ResponseEntity<List<Account>> getMyAccounts(
            Authentication authentication,
            @RequestParam(defaultValue = "0") int pageno,
            @RequestParam(defaultValue = "10") int pagesize) {

        List<Account> accounts = accService.findAccountsByEmail(
                authentication.getName(), pageno, pagesize);

        return ResponseEntity.ok(accounts);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/updateAccount/{id}")
    public ResponseEntity<String> updateAccount(
            @PathVariable long id,
            @RequestBody Account acc) {

        String exacc = accService.updateAccount(id, acc);

        return ResponseEntity.ok(exacc);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/type")
    public ResponseEntity<List<Account>> getAccType(
            @RequestParam String type) {

        List<Account> accounts = accService.getByAccount(type);

        return ResponseEntity.ok(accounts);
    }
}
