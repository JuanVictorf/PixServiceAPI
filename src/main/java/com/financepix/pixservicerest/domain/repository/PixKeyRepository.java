package com.financepix.pixservicerest.domain.repository;

import com.financepix.pixservicerest.domain.model.PixKey;
import com.financepix.pixservicerest.domain.model.PixKeyType;


public interface PixKeyRepository {

    PixKey save(PixKey pixKey);

    boolean existsByKey(String key);

    boolean existsByWalletIdAndType(String walletId, PixKeyType type);
}
