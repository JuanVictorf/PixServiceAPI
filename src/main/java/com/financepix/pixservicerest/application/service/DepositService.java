package com.financepix.pixservicerest.application.service;

import com.financepix.pixservicerest.application.usecase.DepositUseCase;
import com.financepix.pixservicerest.domain.model.LedgerEntry;
import com.financepix.pixservicerest.domain.model.TransactionType;
import com.financepix.pixservicerest.domain.model.Wallet;
import com.financepix.pixservicerest.domain.repository.LedgerRepository;
import com.financepix.pixservicerest.domain.repository.WalletRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Log4j2
@Service
public class DepositService implements DepositUseCase {

    private final WalletRepository walletRepository;
    private final LedgerRepository ledgerRepository;

    public DepositService(WalletRepository walletRepository, LedgerRepository ledgerRepository){
        this.walletRepository = walletRepository;
        this.ledgerRepository = ledgerRepository;
    }

    @Override

    public void deposit(String walletId, BigDecimal amount){
        if(amount.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Amount must be greater than zero");
        }

        Wallet wallet = walletRepository.findById(walletId)
                .orElseThrow(() -> new RuntimeException("Wallet not found"));

        wallet.deposit(amount);
        walletRepository.save(wallet);

        log.info("Deposit with success for walletId: {} , value:: {}", walletId, amount);

        LedgerEntry ledgerEntry = new LedgerEntry(
                UUID.randomUUID().toString(),
                walletId,
                TransactionType.DEPOSIT,
                amount,
                Instant.now()
        );

        ledgerRepository.save(ledgerEntry);

        log.info("Ledger entry created for walletId: {} , value:: {}", walletId, amount);
    }


}
