package com.financepix.pixservicerest.infrastructure.persistence.repository;

import com.financepix.pixservicerest.domain.model.LedgerEntry;
import com.financepix.pixservicerest.infrastructure.persistence.entity.LedgerEntryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;

public interface SpringDataLedgerRepository extends JpaRepository<LedgerEntryEntity, String> {

    List<LedgerEntry> findByWalletIdAndTimestampBefore(String walletId, Instant at);
}
