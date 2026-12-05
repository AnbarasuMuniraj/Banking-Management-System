
package com.app.banking_management.service;

import java.util.List;

import com.app.banking_management.entity.Beneficiary;
import com.app.banking_management.entity.User;
import com.app.banking_management.repository.BeneficiaryRepository;
import com.app.banking_management.repository.UserRepository;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

@Service
public class BeneficiaryService {

    private final BeneficiaryRepository beneficiaryRepository;
    private final UserRepository userRepository;

    public BeneficiaryService(
            BeneficiaryRepository beneficiaryRepository,
            UserRepository userRepository) {

        this.beneficiaryRepository = beneficiaryRepository;
        this.userRepository = userRepository;
    }

    public Beneficiary addBeneficiary(
            Beneficiary beneficiary, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        beneficiary.setUser(user);

        return beneficiaryRepository.save(beneficiary);
    }

    public List<Beneficiary> getAllBeneficiaries(String email) {
        return beneficiaryRepository.findByUser_Email(email);
    }

    public Beneficiary getBeneficiaryById(Long id, String email) {

        Beneficiary beneficiary = beneficiaryRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Beneficiary not found"));

        checkOwnership(beneficiary, email);

        return beneficiary;
    }

    public Beneficiary updateBeneficiary(
            Long id, Beneficiary updatedBeneficiary, String email) {

        Beneficiary existing = getBeneficiaryById(id, email);

        existing.setBeneficiaryName(
                updatedBeneficiary.getBeneficiaryName());

        existing.setAccountNumber(
                updatedBeneficiary.getAccountNumber());

        existing.setIfscCode(
                updatedBeneficiary.getIfscCode());

        existing.setBankName(
                updatedBeneficiary.getBankName());

        return beneficiaryRepository.save(existing);
    }

    public void deleteBeneficiary(Long id, String email) {

        Beneficiary beneficiary = getBeneficiaryById(id, email);

        beneficiaryRepository.delete(beneficiary);
    }

    private void checkOwnership(Beneficiary beneficiary, String email) {

        if (!beneficiary.getUser().getEmail().equals(email)) {
            throw new AccessDeniedException(
                    "You cannot access another user's beneficiary");
        }
    }
}
