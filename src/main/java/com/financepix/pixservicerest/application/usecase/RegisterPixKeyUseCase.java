package com.financepix.pixservicerest.application.usecase;

import com.financepix.pixservicerest.domain.model.PixKey;
import com.financepix.pixservicerest.domain.model.PixKeyType;

public interface RegisterPixKeyUseCase {

    PixKey register(String walletId, PixKeyType type, String key);

}
