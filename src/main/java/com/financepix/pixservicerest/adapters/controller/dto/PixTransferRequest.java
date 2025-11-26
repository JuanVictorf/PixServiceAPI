package com.financepix.pixservicerest.adapters.controller.dto;


import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record PixTransferRequest(

        @NotNull(message = "fromWalletId is required")
        String fromWalletId,
        @NotNull(message = "toWalletId is required")
        String toWalletId,
        @NotNull(message = "amount is required")
        @DecimalMin(value = "0.01", message = "amount must be greater than 0.01")
        BigDecimal amount
) {}
