package com.financepix.pixservicerest.application.usecase;

import java.math.BigDecimal;

public interface WithdrawUseCase {
    void withdraw(String walletId, BigDecimal amount);
}
