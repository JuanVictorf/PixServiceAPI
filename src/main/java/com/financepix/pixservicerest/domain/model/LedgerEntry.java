package com.financepix.pixservicerest.domain.model;

import java.math.BigDecimal;
import java.time.Instant;

public class LedgerEntry {


    private final String id;
    private final String walletId;
    private final TransactionType type;
    private final BigDecimal amount;
    private final Instant timestamp;


    public LedgerEntry(String id, String walletId, TransactionType type, BigDecimal amount, Instant timestamp) {
        this.id = id;
        this.walletId = walletId;
        this.type = type;
        this.amount = amount;
        this.timestamp = timestamp;
    }

    public String getId() {
        return id;
    }

    public String getWalletId() {
        return walletId;
    }

    public TransactionType getType() {
        return type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public Instant getTimestamp() {
        return timestamp;
    }
}
