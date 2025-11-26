package com.financepix.pixservicerest.application.service;

import com.financepix.pixservicerest.application.usecase.GetWalletBalanceUseCase;
import com.financepix.pixservicerest.domain.repository.WalletRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class GetWalletBalanceService implements GetWalletBalanceUseCase {

    private final WalletRepository walletRepository;

    public GetWalletBalanceService(WalletRepository walletRepository){
        this.walletRepository = walletRepository;
    }

    @Override
    public BigDecimal getBalance(String walletId){
        return walletRepository.findById(walletId)
                .orElseThrow(() -> new RuntimeException("Wallet not found"))
                .getBalance();

    }

}
