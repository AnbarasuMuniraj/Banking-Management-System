
package com.app.banking_management.controller;

import com.app.banking_management.entity.Beneficiary;
import com.app.banking_management.service.BeneficiaryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/beneficiaries")
public class BeneficiaryController {

    private final BeneficiaryService beneficiaryService;

    public BeneficiaryController(
            BeneficiaryService beneficiaryService) {
        this.beneficiaryService = beneficiaryService;
    }

    @PostMapping
    public ResponseEntity<Beneficiary> addBeneficiary(
            @RequestBody Beneficiary beneficiary,
            Authentication authentication) {

        Beneficiary savedBeneficiary =
                beneficiaryService.addBeneficiary(
                        beneficiary, authentication.getName());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedBeneficiary);
    }

    @GetMapping
    public ResponseEntity<List<Beneficiary>> getAllBeneficiaries(
            Authentication authentication) {

        List<Beneficiary> beneficiaries =
                beneficiaryService.getAllBeneficiaries(
                        authentication.getName());

        return ResponseEntity.ok(beneficiaries);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Beneficiary> getBeneficiaryById(
            @PathVariable Long id,
            Authentication authentication) {

        Beneficiary beneficiary =
                beneficiaryService.getBeneficiaryById(
                        id, authentication.getName());

        return ResponseEntity.ok(beneficiary);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Beneficiary> updateBeneficiary(
            @PathVariable Long id,
            @RequestBody Beneficiary beneficiary,
            Authentication authentication) {

        Beneficiary updatedBeneficiary =
                beneficiaryService.updateBeneficiary(
                        id, beneficiary, authentication.getName());

        return ResponseEntity.ok(updatedBeneficiary);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBeneficiary(
            @PathVariable Long id,
            Authentication authentication) {

        beneficiaryService.deleteBeneficiary(
                id, authentication.getName());

        return ResponseEntity.ok("Beneficiary deleted successfully");
    }
}
