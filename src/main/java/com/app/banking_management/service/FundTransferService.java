
package com.app.banking_management.service;

import com.app.banking_management.entity.Account;
import com.app.banking_management.entity.FundTransfer;
import com.app.banking_management.entity.Transaction;
import com.app.banking_management.exception.FundTransferException;
import com.app.banking_management.repository.AccountRepository;
import com.app.banking_management.repository.FundTransferRepository;
import com.app.banking_management.repository.TransactioRepoository;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class FundTransferService {

    private final AccountRepository accountRepository;
    private final FundTransferRepository fundTransferRepository;
    private final TransactioRepoository transactionRepository;

    public FundTransferService(
            AccountRepository accountRepository,
            FundTransferRepository fundTransferRepository,
            TransactioRepoository transactionRepository) {

        this.accountRepository = accountRepository;
        this.fundTransferRepository = fundTransferRepository;
        this.transactionRepository = transactionRepository;
    }

    @Transactional
    public FundTransfer transferMoney(
            long senderAccountId,
            long receiverAccountId,
            BigDecimal amount,
            String email) {

        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new FundTransferException("Invalid transfer amount");
        }

        if (senderAccountId == receiverAccountId) {
            throw new FundTransferException(
                    "Sender and receiver accounts cannot be same");
        }

        Account sender = accountRepository.findById(senderAccountId)
                .orElseThrow(() ->
                        new FundTransferException("Sender account not found"));

        Account receiver = accountRepository.findById(receiverAccountId)
                .orElseThrow(() ->
                        new FundTransferException("Receiver account not found"));

        if (!sender.getUser().getEmail().equals(email)) {
            throw new AccessDeniedException(
                    "You cannot transfer money from another user's account");
        }

        if (sender.getBalance() == null ||
                sender.getBalance().compareTo(amount) < 0) {
            throw new FundTransferException("Insufficient balance");
        }

        if (receiver.getBalance() == null) {
            throw new FundTransferException("Receiver balance is unavailable");
        }

        sender.setBalance(sender.getBalance().subtract(amount));
        receiver.setBalance(receiver.getBalance().add(amount));

        accountRepository.save(sender);
        accountRepository.save(receiver);

        FundTransfer fundTransfer = new FundTransfer();
        fundTransfer.setSenderAccount(sender);
        fundTransfer.setReceiverAccount(receiver);
        fundTransfer.setAmount(amount);
        fundTransfer.setStatus("SUCCESS");

        FundTransfer savedTransfer =
                fundTransferRepository.save(fundTransfer);

        Transaction debit = new Transaction();
        debit.setAccount(sender);
        debit.setAmount(amount);
        debit.setTransType("DEBIT");

        transactionRepository.save(debit);

        Transaction credit = new Transaction();
        credit.setAccount(receiver);
        credit.setAmount(amount);
        credit.setTransType("CREDIT");

        transactionRepository.save(credit);

        return savedTransfer;
    }

    public List<FundTransfer> getSentTransfers(String email) {
        return fundTransferRepository.findSentTransfersByEmail(email);
    }

    public List<FundTransfer> getReceivedTransfers(String email) {
        return fundTransferRepository.findReceivedTransfersByEmail(email);
    }

    public List<FundTransfer> getAllUserTransfers(String email) {
        List<FundTransfer> sent = getSentTransfers(email);
        List<FundTransfer> received = getReceivedTransfers(email);

        java.util.Map<Long, FundTransfer> transfers = new java.util.LinkedHashMap<>();

        sent.forEach(transfer -> transfers.put(transfer.getId(), transfer));
        received.forEach(transfer -> transfers.put(transfer.getId(), transfer));

        return new java.util.ArrayList<>(transfers.values());
    }
}
