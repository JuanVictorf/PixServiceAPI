package com.financepix.pixservicerest.application.usecase;

import java.math.BigDecimal;

public interface DepositUseCase {

    void deposit(String walletId, BigDecimal amount);
}
