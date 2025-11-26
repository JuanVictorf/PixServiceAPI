package com.financepix.pixservicerest.application.service;

import com.financepix.pixservicerest.application.usecase.WithdrawUseCase;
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
public class WithdrawService implements WithdrawUseCase {

    private final WalletRepository walletRepository;
    private  final LedgerRepository ledgerRepository;

    public WithdrawService(WalletRepository walletRepository,
                           LedgerRepository ledgerRepository){
        this.walletRepository = walletRepository;
        this.ledgerRepository = ledgerRepository;
    }

    @Override
    public void withdraw(String walletId, BigDecimal amount){
        Wallet wallet = walletRepository.findById(walletId)
                .orElseThrow(()-> new RuntimeException("Wallet not found"));

        if(wallet.getBalance().compareTo(amount) < 0){
            log.info("Insufficient value for withdraw walletId: {}", walletId);
            throw new RuntimeException("Insufficient value");
        }

        wallet.withdraw(amount);

        walletRepository.save(wallet);

        log.info("Withdraw as been success for walletId: {}, value: {}", walletId, amount);

        LedgerEntry ledgerEntry = new LedgerEntry(
                UUID.randomUUID().toString(),
                walletId,
                TransactionType.WITHDRAW,
                amount,
                Instant.now()
        );

        ledgerRepository.save(ledgerEntry);
    }

}
