package com.financepix.pixservicerest.domain.model;

import java.math.BigDecimal;
import java.time.Instant;

public class PixTransfer {

    private final String id;
    private final String fromWalletId;
    private final String toWalletId;
    private final BigDecimal amount;
    private final Instant timestamp;
    private final String endToEndId;
    private PixTransferStatus status;

    public PixTransfer(String id, String fromWalletId, String toWalletId, BigDecimal amount, Instant timestamp, String endToEndId, PixTransferStatus status) {
        if(amount == null || amount.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Amount must be positive");
        }

        this.id = id;
        this.fromWalletId = fromWalletId;
        this.toWalletId = toWalletId;
        this.amount = amount;
        this.timestamp = timestamp;
        this.endToEndId = endToEndId;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public String getFromWalletId() {
        return fromWalletId;
    }

    public String getToWalletId() {
        return toWalletId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public String getEndToEndId() {
        return endToEndId;
    }

    public PixTransferStatus getStatus() {
        return status;
    }

    public void setStatus(PixTransferStatus status) {
        this.status = status;
    }
}
