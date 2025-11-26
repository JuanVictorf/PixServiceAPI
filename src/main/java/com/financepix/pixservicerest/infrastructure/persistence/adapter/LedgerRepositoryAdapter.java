package com.financepix.pixservicerest.infrastructure.persistence.adapter;

import com.financepix.pixservicerest.domain.model.LedgerEntry;
import com.financepix.pixservicerest.domain.repository.LedgerRepository;
import com.financepix.pixservicerest.infrastructure.persistence.entity.LedgerEntryEntity;
import com.financepix.pixservicerest.infrastructure.persistence.repository.SpringDataLedgerRepository;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class LedgerRepositoryAdapter implements LedgerRepository {


    private final SpringDataLedgerRepository springDataLedgerRepository;

    public LedgerRepositoryAdapter(SpringDataLedgerRepository springDataLedgerRepository){
        this.springDataLedgerRepository = springDataLedgerRepository;
    }

    @Override
    public LedgerEntry save(LedgerEntry ledgerEntry){
        LedgerEntryEntity entity = new LedgerEntryEntity(
                ledgerEntry.getId(),
                ledgerEntry.getWalletId(),
                ledgerEntry.getType(),
                ledgerEntry.getAmount(),
                ledgerEntry.getTimestamp()
        );

        LedgerEntryEntity saved = springDataLedgerRepository.save(entity);

        return new LedgerEntry(
                saved.getId(),
                saved.getWalletId(),
                saved.getType(),
                saved.getAmount(),
                saved.getTimestamp()
        );
    }

    public List<LedgerEntry> findByWalletIdAndTimestampBefore(String walletId, Instant at){
        return springDataLedgerRepository.findByWalletIdAndTimestampBefore(walletId, at)
                .stream()
                .map(wallet -> new LedgerEntry(
                        wallet.getId(),
                        wallet.getWalletId(),
                        wallet.getType(),
                        wallet.getAmount(),
                        wallet.getTimestamp()
                )).collect(Collectors.toList());
    }

}
