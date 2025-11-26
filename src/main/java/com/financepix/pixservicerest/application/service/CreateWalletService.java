package com.financepix.pixservicerest.application.service;

import com.financepix.pixservicerest.application.usecase.CreateWalletUseCase;
import com.financepix.pixservicerest.domain.model.Wallet;
import com.financepix.pixservicerest.domain.repository.WalletRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Log4j2
@Service
public class CreateWalletService implements CreateWalletUseCase {

    private final WalletRepository walletRepository;

    public CreateWalletService(WalletRepository walletRepository){
        this.walletRepository = walletRepository;
    }

    @Override
    public Wallet create(){
        Wallet wallet = new Wallet(UUID.randomUUID().toString(), BigDecimal.ZERO);
        Wallet saved = walletRepository.save(wallet);

        log.info("Wallet created with id: {} ", saved.getId());

        return saved;
    }

}
