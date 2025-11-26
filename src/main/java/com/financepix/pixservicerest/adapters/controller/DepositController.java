package com.financepix.pixservicerest.adapters.controller;

import com.financepix.pixservicerest.adapters.controller.dto.DepositRequest;
import com.financepix.pixservicerest.application.usecase.DepositUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/wallets/{walletId}/deposit")
public class DepositController {

    private final DepositUseCase depositUseCase;

    public DepositController(DepositUseCase depositUseCase){
        this.depositUseCase = depositUseCase;
    }

    @PostMapping
    public ResponseEntity<Void> deposit(
            @PathVariable String walletId,
            @RequestBody DepositRequest request
            ){
        depositUseCase.deposit(walletId, request.amount());
        return ResponseEntity.ok().build();
    }
}
