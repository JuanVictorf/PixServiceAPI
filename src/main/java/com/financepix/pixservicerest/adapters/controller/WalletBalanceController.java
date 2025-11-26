package com.financepix.pixservicerest.adapters.controller;

import com.financepix.pixservicerest.adapters.controller.dto.WalletBalanceResponse;
import com.financepix.pixservicerest.application.usecase.GetHistoricalBalanceUseCase;
import com.financepix.pixservicerest.application.usecase.GetWalletBalanceUseCase;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.Instant;

@RestController
@RequestMapping("/wallets/{walletId}/balance")
public class WalletBalanceController {

    private final GetWalletBalanceUseCase getWalletBalanceUseCase;
    private final GetHistoricalBalanceUseCase getHistoricalBalanceUseCase;

    public WalletBalanceController(GetWalletBalanceUseCase getWalletBalanceUseCase,
                                   GetHistoricalBalanceUseCase getHistoricalBalanceUseCase){
        this.getWalletBalanceUseCase = getWalletBalanceUseCase;
        this.getHistoricalBalanceUseCase = getHistoricalBalanceUseCase;
    }

    @GetMapping
    public ResponseEntity<BigDecimal> getBalance(@PathVariable String walletId,
                                                 @RequestParam(required = false)
                                                 @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
                                                 Instant at){
        if(at == null){
            BigDecimal balance = getWalletBalanceUseCase.getBalance(walletId);
            return ResponseEntity.ok(balance);
        }

        BigDecimal balance = getHistoricalBalanceUseCase.getBalanceAt(walletId, at);

        return ResponseEntity.ok(balance);
    }

}
