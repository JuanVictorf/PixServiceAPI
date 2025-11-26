package com.financepix.pixservicerest.domain.repository;

import com.financepix.pixservicerest.domain.model.LedgerEntry;

import java.time.Instant;
import java.util.List;

public interface LedgerRepository {

    LedgerEntry save(LedgerEntry ledgerEntry);

    List<LedgerEntry> findByWalletIdAndTimestampBefore(String walletId, Instant at);

}
