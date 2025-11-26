package com.financepix.pixservicerest.domain.model;

public class PixKey {


    private final String id;
    private final String walletId;
    private final PixKeyType type;
    private final String key;

    public PixKey(String id, String walletId, PixKeyType type, String key) {
        this.id = id;
        this.walletId = walletId;
        this.type = type;
        this.key = key;
    }

    public String getId() {
        return id;
    }

    public String getWalletId() {
        return walletId;
    }

    public PixKeyType getType() {
        return type;
    }

    public String getKey() {
        return key;
    }
}
