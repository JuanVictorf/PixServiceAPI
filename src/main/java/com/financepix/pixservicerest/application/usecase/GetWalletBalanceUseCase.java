package com.financepix.pixservicerest.application.usecase;

import java.math.BigDecimal;

public interface GetWalletBalanceUseCase {

    BigDecimal getBalance(String walletId);
}
