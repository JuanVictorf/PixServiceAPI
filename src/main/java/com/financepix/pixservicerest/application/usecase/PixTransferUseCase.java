package com.financepix.pixservicerest.application.usecase;

import java.math.BigDecimal;

public interface PixTransferUseCase {

    void transfer(String fromWalletId,
                  String toWalletId,
                  BigDecimal amount,
                  String idempotencyKey);
}
