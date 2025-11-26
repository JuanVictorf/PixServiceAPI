package com.financepix.pixservicerest.adapters.controller;

import com.financepix.pixservicerest.adapters.controller.dto.WithdrawRequest;
import com.financepix.pixservicerest.application.usecase.WithdrawUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/wallets/{walletId}")
public class WalletTransactionController {

    private final WithdrawUseCase withdrawUseCase;

    public WalletTransactionController(WithdrawUseCase withdrawUseCase){
        this.withdrawUseCase = withdrawUseCase;
    }

    @PostMapping("/withdraw")
    public ResponseEntity<Void> withdraw(
            @PathVariable String walletId,
            @RequestBody WithdrawRequest request){

        withdrawUseCase.withdraw(walletId, request.amount());

        return ResponseEntity.ok().build();
    }
}
