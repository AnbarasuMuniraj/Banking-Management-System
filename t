[1mdiff --git a/src/main/java/com/app/banking_management/controller/LoanController.java b/src/main/java/com/app/banking_management/controller/LoanController.java[m
[1mnew file mode 100644[m
[1mindex 0000000..56dcfd3[m
[1m--- /dev/null[m
[1m+++ b/src/main/java/com/app/banking_management/controller/LoanController.java[m
[36m@@ -0,0 +1,43 @@[m
[32m+[m[32mpackage com.app.banking_management.controller;[m
[32m+[m
[32m+[m[32mimport com.app.banking_management.entity.Loan;[m
[32m+[m[32mimport com.app.banking_management.service.LoanService;[m
[32m+[m[32mimport org.springframework.beans.factory.annotation.Autowired;[m
[32m+[m[32mimport org.springframework.http.HttpStatus;[m
[32m+[m[32mimport org.springframework.http.ResponseEntity;[m
[32m+[m[32mimport org.springframework.web.bind.annotation.*;[m
[32m+[m
[32m+[m[32mimport java.util.List;[m
[32m+[m
[32m+[m[32m@RestController[m
[32m+[m[32mpublic class LoanController {[m
[32m+[m[32m    @Autowired[m
[32m+[m[32m    private LoanService loanService;[m
[32m+[m[32m    @PostMapping("/saveLoan")[m
[32m+[m[32m    public ResponseEntity<Loan> saveLoan(@RequestBody Loan loan)[m
[32m+[m[32m    {[m
[32m+[m[32m      Loan loa =  loanService.saveLoan(loan);[m
[32m+[m[32m        return ResponseEntity.status(HttpStatus.ACCEPTED).body(loa);[m
[32m+[m[32m    }[m
[32m+[m[32m    @GetMapping("/findByid/{id}")[m
[32m+[m[32m    public ResponseEntity<Loan> findLoanById(@PathVariable Long id){[m
[32m+[m[32m        Loan loan1=loanService.findLoan(id);[m
[32m+[m[32m        return ResponseEntity.status(HttpStatus.OK).body(loan1);[m
[32m+[m[32m    }[m
[32m+[m[32m    @GetMapping("/findAll")[m
[32m+[m[32m    public  ResponseEntity<List<Loan>> findAll(@RequestParam int pageno,@RequestParam  int pageSize){[m
[32m+[m[32m        List<Loan> l=loanService.findAllLoan(pageno,pageSize);[m
[32m+[m[32m        return ResponseEntity.status(HttpStatus.OK).body(l);[m
[32m+[m[32m    }[m
[32m+[m[32m    @PutMapping("/updateLoan/{id}")[m
[32m+[m[32m    public ResponseEntity<String> updateLoan(@PathVariable  long id,@RequestBody Loan loan){[m
[32m+[m[32m        String loan2=loanService.updateLoan(id,loan);[m
[32m+[m[32m        return  ResponseEntity.status(HttpStatus.ACCEPTED).body(loan2);[m
[32m+[m[32m    }[m
[32m+[m[32m    @DeleteMapping("/deleteLoan/{id}")[m
[32m+[m[32m    public ResponseEntity<String> deleteLoan(long id){[m
[32m+[m[32m        String loan3= loanService.deleteLoan(id);[m
[32m+[m[32m        return ResponseEntity.status(HttpStatus.OK).body(loan3);[m
[32m+[m[32m    }[m
[32m+[m
[32m+[m[32m}[m
[1mdiff --git a/src/main/java/com/app/banking_management/entity/Loan.java b/src/main/java/com/app/banking_management/entity/Loan.java[m
[1mnew file mode 100644[m
[1mindex 0000000..c6a3a9f[m
[1m--- /dev/null[m
[1m+++ b/src/main/java/com/app/banking_management/entity/Loan.java[m
[36m@@ -0,0 +1,66 @@[m
[32m+[m[32mpackage com.app.banking_management.entity;[m
[32m+[m
[32m+[m[32mimport jakarta.persistence.*;[m
[32m+[m[32mimport lombok.Getter;[m
[32m+[m[32mimport lombok.Setter;[m
[32m+[m
[32m+[m[32mimport java.time.LocalDateTime;[m
[32m+[m[32m@Entity[m
[32m+[m[32m@Getter[m
[32m+[m[32m@Setter[m
[32m+[m[32m@Table(name = "Loan")[m
[32m+[m[32mpublic class Loan {[m
[32m+[m[32m    @Id[m
[32m+[m[32m    @GeneratedValue(strategy = GenerationType.IDENTITY)[m
[32m+[m[32m    private Long id;[m
[32m+[m[32m    private String loanType;[m
[32m+[m[32m    private LocalDateTime issuedAt;[m
[32m+[m[32m    private double amount;[m
[32m+[m[32m    @ManyToOne[m
[32m+[m[32m    @JoinColumn(name="user_id")[m
[32m+[m[32m    private User user;[m
[32m+[m[32m    @PrePersist[m
[32m+[m[32m    public void onCreate(){[m
[32m+[m[32m        issuedAt=LocalDateTime.now();[m
[32m+[m[32m    }[m
[32m+[m
[32m+[m[32m    public Long getId() {[m
[32m+[m[32m        return id;[m
[32m+[m[32m    }[m
[32m+[m
[32m+[m[32m    public void setId(Long id) {[m
[32m+[m[32m        this.id = id;[m
[32m+[m[32m    }[m
[32m+[m
[32m+[m[32m    public String getLoanType() {[m
[32m+[m[32m        return loanType;[m
[32m+[m[32m    }[m
[32m+[m
[32m+[m[32m    public void setLoanType(String loanType) {[m
[32m+[m[32m        this.loanType = loanType;[m
[32m+[m[32m    }[m
[32m+[m
[32m+[m[32m    public LocalDateTime getIssuedAt() {[m
[32m+[m[32m        return issuedAt;[m
[32m+[m[32m    }[m
[32m+[m
[32m+[m[32m    public void setIssuedAt(LocalDateTime issuedAt) {[m
[32m+[m[32m        this.issuedAt = issuedAt;[m
[32m+[m[32m    }[m
[32m+[m
[32m+[m[32m    public double getAmount() {[m
[32m+[m[32m        return amount;[m
[32m+[m[32m    }[m
[32m+[m
[32m+[m[32m    public void setAmount(double amount) {[m
[32m+[m[32m        this.amount = amount;[m
[32m+[m[32m    }[m
[32m+[m
[32m+[m[32m    public User getUser() {[m
[32m+[m[32m        return user;[m
[32m+[m[32m    }[m
[32m+[m
[32m+[m[32m    public void setUser(User user) {[m
[32m+[m[32m        this.user = user;[m
[32m+[m[32m    }[m
[32m+[m[32m}[m
[1mdiff --git a/src/main/java/com/app/banking_management/exception/LoanNotFoundException.java b/src/main/java/com/app/banking_management/exception/LoanNotFoundException.java[m
[1mnew file mode 100644[m
[1mindex 0000000..86cdf1e[m
[1m--- /dev/null[m
[1m+++ b/src/main/java/com/app/banking_management/exception/LoanNotFoundException.java[m
[36m@@ -0,0 +1,7 @@[m
[32m+[m[32mpackage com.app.banking_management.exception;[m
[32m+[m
[32m+[m[32mpublic class LoanNotFoundException extends  RuntimeException{[m
[32m+[m[32m    public LoanNotFoundException (String msg){[m
[32m+[m[32m        super(msg);[m
[32m+[m[32m    }[m
[32m+[m[32m}[m
[1mdiff --git a/src/main/java/com/app/banking_management/repository/LoanRepoository.java b/src/main/java/com/app/banking_management/repository/LoanRepoository.java[m
[1mnew file mode 100644[m
[1mindex 0000000..d3fc02e[m
[1m--- /dev/null[m
[1m+++ b/src/main/java/com/app/banking_management/repository/LoanRepoository.java[m
[36m@@ -0,0 +1,9 @@[m
[32m+[m[32mpackage com.app.banking_management.repository;[m
[32m+[m
[32m+[m[32mimport com.app.banking_management.entity.Loan;[m
[32m+[m[32mimport org.springframework.data.jpa.repository.JpaRepository;[m
[32m+[m[32mimport org.springframework.stereotype.Repository;[m
[32m+[m
[32m+[m[32m@Repository[m
[32m+[m[32mpublic interface LoanRepoository extends JpaRepository<Loan,Long> {[m
[32m+[m[32m}[m
[1mdiff --git a/src/main/java/com/app/banking_management/service/LoanService.java b/src/main/java/com/app/banking_management/service/LoanService.java[m
[1mnew file mode 100644[m
[1mindex 0000000..2627732[m
[1m--- /dev/null[m
[1m+++ b/src/main/java/com/app/banking_management/service/LoanService.java[m
[36m@@ -0,0 +1,57 @@[m
[32m+[m[32mpackage com.app.banking_management.service;[m
[32m+[m
[32m+[m[32mimport com.app.banking_management.entity.Loan;[m
[32m+[m[32mimport com.app.banking_management.entity.User;[m
[32m+[m[32mimport com.app.banking_management.exception.LoanNotFoundException;[m
[32m+[m[32mimport com.app.banking_management.exception.UserNotFoundException;[m
[32m+[m[32mimport com.app.banking_management.repository.LoanRepoository;[m
[32m+[m[32mimport com.app.banking_management.repository.UserRepository;[m
[32m+[m[32mimport org.springframework.beans.factory.annotation.Autowired;[m
[32m+[m[32mimport org.springframework.boot.webmvc.autoconfigure.WebMvcProperties;[m
[32m+[m[32mimport org.springframework.data.domain.PageRequest;[m
[32m+[m[32mimport org.springframework.data.domain.Pageable;[m
[32m+[m[32mimport org.springframework.stereotype.Service;[m
[32m+[m
[32m+[m[32mimport java.util.List;[m
[32m+[m
[32m+[m[32m@Service[m
[32m+[m[32mpublic class LoanService {[m
[32m+[m[32m    @Autowired[m
[32m+[m[32m    private UserRepository u