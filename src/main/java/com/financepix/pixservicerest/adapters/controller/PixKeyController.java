package com.financepix.pixservicerest.adapters.controller;

import com.financepix.pixservicerest.adapters.controller.dto.RegisterPixKeyRequest;
import com.financepix.pixservicerest.application.usecase.RegisterPixKeyUseCase;
import com.financepix.pixservicerest.domain.model.PixKey;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/wallets/{walletId}/pix-keys")
public class PixKeyController {

    private final RegisterPixKeyUseCase registerPixKeyUseCase;

    public PixKeyController(RegisterPixKeyUseCase registerPixKeyUseCase){
        this.registerPixKeyUseCase = registerPixKeyUseCase;
    }


    @PostMapping
    public ResponseEntity<PixKey> register(
            @PathVariable String walletId,
            @RequestBody RegisterPixKeyRequest request){

        registerPixKeyUseCase.register(walletId, request.type() ,request.key());

        return ResponseEntity.ok().build();
    }
}
