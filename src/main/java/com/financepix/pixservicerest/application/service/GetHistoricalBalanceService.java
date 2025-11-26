package com.financepix.pixservicerest.application.service;

import com.financepix.pixservicerest.application.usecase.GetHistoricalBalanceUseCase;
import com.financepix.pixservicerest.domain.model.LedgerEntry;
import com.financepix.pixservicerest.domain.repository.LedgerRepository;
import com.financepix.pixservicerest.domain.repository.WalletRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Service
public class GetHistoricalBalanceService implements GetHistoricalBalanceUseCase {

    private final WalletRepository walletRepository;
    private final LedgerRepository ledgerRepository;

    public GetHistoricalBalanceService(WalletRepository walletRepository, LedgerRepository ledgerRepository){
        this.walletRepository = walletRepository;
        this.ledgerRepository = ledgerRepository;
    }

    @Override
    public BigDecimal getBalanceAt(String walletId, Instant at){
        walletRepository.findById(walletId)
                .orElseThrow(() -> new RuntimeException("Wallet not found"));

        List<LedgerEntry> entries = ledgerRepository.findByWalletIdAndTimestampBefore(walletId, at);

        BigDecimal balance = BigDecimal.ZERO;

        for(LedgerEntry entry : entries){
            switch (entry.getType()){
                case DEPOSIT, PIX_RECEIVE -> {

                    balance = balance.add(entry.getAmount());
                }
                case WITHDRAW, PIX_SEND -> {
                    balance = balance.subtract(entry.getAmount());
                }
            }
        }
        return balance;
    }

}
