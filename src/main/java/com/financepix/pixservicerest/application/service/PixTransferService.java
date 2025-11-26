package com.financepix.pixservicerest.application.service;

import com.financepix.pixservicerest.application.usecase.PixTransferUseCase;
import com.financepix.pixservicerest.domain.model.LedgerEntry;
import com.financepix.pixservicerest.domain.model.PixTransfer;
import com.financepix.pixservicerest.domain.model.PixTransferStatus;
import com.financepix.pixservicerest.domain.model.TransactionType;
import com.financepix.pixservicerest.domain.model.Wallet;
import com.financepix.pixservicerest.domain.repository.IdempotencyRepository;
import com.financepix.pixservicerest.domain.repository.LedgerRepository;
import com.financepix.pixservicerest.domain.repository.PixTransferRepository;
import com.financepix.pixservicerest.domain.repository.WalletRepository;
import jakarta.transaction.Transactional;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Log4j2
@Service
public class PixTransferService implements PixTransferUseCase {

    private final WalletRepository walletRepository;
    private final LedgerRepository ledgerRepository;
    private final IdempotencyRepository idempotencyRepository;
    private final PixTransferRepository pixTransferRepository;


    public PixTransferService(WalletRepository walletRepository,
                              LedgerRepository ledgerRepository,
                              IdempotencyRepository idempotencyRepository,
                              PixTransferRepository pixTransferRepository){
        this.walletRepository = walletRepository;
        this.ledgerRepository = ledgerRepository;
        this.idempotencyRepository = idempotencyRepository;
        this.pixTransferRepository = pixTransferRepository;
    }

    @Override
    @Transactional
    public void transfer(String fromWalletId,
                         String toWalletId,
                         BigDecimal amount,
                         String idempotencyKey){

        if(idempotencyRepository.exists(idempotencyKey)){
            log.warn("Retentativa de transferência detectada - idempotencyKey: {} ", idempotencyKey);
            return;
        }

        if(amount == null || amount.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Amount must be greater than zero");
        }

        Wallet fromWallet = walletRepository.findByIdForUpdate(fromWalletId)
                .orElseThrow(() -> new RuntimeException("Origin wallet not found"));

        Wallet toWallet = walletRepository.findByIdForUpdate(toWalletId)
                .orElseThrow(() -> new RuntimeException("Destine wallet not found"));


        if(fromWallet.getBalance().compareTo(amount) < 0){
            throw new RuntimeException("Insufficient balance origin");
        }

        log.info("Iniciando transferência PIX - idempotencyKey: {}, de: {}, para: {}, valor: {}",
                idempotencyKey,
                fromWalletId,
                toWalletId,
                amount);

        fromWallet.withdraw(amount);
        walletRepository.save(fromWallet);

        toWallet.deposit(amount);
        walletRepository.save(toWallet);

        log.info("Débito realizado - Carteira: {}, Valor: {}", fromWalletId, amount);
        log.info("Crédito realizado - Carteira: {}, Valor: {}", toWalletId, amount);

        Instant now = Instant.now();

        ledgerRepository.save( new LedgerEntry(
                UUID.randomUUID().toString(),
                fromWalletId,
                TransactionType.PIX_SEND,
                amount,
                now
        ));

        ledgerRepository.save(new LedgerEntry(
                UUID.randomUUID().toString(),
                toWalletId,
                TransactionType.PIX_RECEIVE,
                amount,
                now
        ));

        String e2e = UUID.randomUUID().toString();

        PixTransfer transfer = new PixTransfer(
                UUID.randomUUID().toString(),
                fromWalletId,
                toWalletId,
                amount,
                now,
                e2e,
                PixTransferStatus.PENDING

        );

        pixTransferRepository.save(transfer);

        idempotencyRepository.register(idempotencyKey);

        log.info("Chave de idempotência registrada: {}", idempotencyKey);

    }

}
