
package com.app.banking_management.controller;

import com.app.banking_management.entity.FundTransfer;
import com.app.banking_management.service.FundTransferService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/fund-transfer")
public class FundTransferController {

    private final FundTransferService fundTransferService;

    public FundTransferController(
            FundTransferService fundTransferService) {

        this.fundTransferService = fundTransferService;
    }


    @PostMapping
    public ResponseEntity<FundTransfer> transferMoney(
            @RequestParam long senderAccountId,
            @RequestParam long receiverAccountId,
            @RequestParam BigDecimal amount) {

        FundTransfer transfer =
                fundTransferService.transferMoney(
                        senderAccountId,
                        receiverAccountId,
                        amount);

        return new ResponseEntity<>(
                transfer,
                HttpStatus.CREATED);
    }
}
