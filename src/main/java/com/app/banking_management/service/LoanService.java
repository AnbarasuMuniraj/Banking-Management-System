
package com.app.banking_management.service;

import com.app.banking_management.entity.Loan;
import com.app.banking_management.entity.User;
import com.app.banking_management.exception.LoanNotFoundException;
import com.app.banking_management.exception.UserNotFoundException;
import com.app.banking_management.repository.LoanRepoository;
import com.app.banking_management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoanService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private LoanRepoository loanRepo;

    public Loan saveLoan(Loan loan, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UserNotFoundException("User not found"));

        loan.setUser(user);

        return loanRepo.save(loan);
    }

    public Loan findLoan(long id) {

        return loanRepo.findById(id)
                .orElseThrow(() ->
                        new LoanNotFoundException("Loan Not Found"));
    }

    public List<Loan> findLoansByEmail(String email) {
        return loanRepo.findByUser_Email(email);
    }

    public List<Loan> findAllLoan(int pageno, int pageSize) {

        Pageable pageable = PageRequest.of(pageno, pageSize);

        return loanRepo.findAll(pageable).getContent();
    }

    public String updateLoan(long id, Loan loan) {

        Loan exloan = loanRepo.findById(id)
                .orElseThrow(() ->
                        new LoanNotFoundException("Loan not found"));

        exloan.setLoanType(loan.getLoanType());
        exloan.setAmount(loan.getAmount());

        loanRepo.save(exloan);

        return "Loan updated";
    }

    public String deleteLoan(Long id) {

        Loan loan = loanRepo.findById(id)
                .orElseThrow(() ->
                        new LoanNotFoundException("Loan not found"));

        loanRepo.delete(loan);

        return "Loan deleted";
    }
}
