package com.financepix.pixservicerest.application.usecase;

import java.math.BigDecimal;
import java.time.Instant;

public interface GetHistoricalBalanceUseCase {

    BigDecimal getBalanceAt(String walletId, Instant at);
}
