package com.financepix.pixservicerest.adapters.controller;

import com.financepix.pixservicerest.adapters.controller.dto.PixTransferRequest;
import com.financepix.pixservicerest.application.usecase.PixTransferUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pix/transfers")
public class PixTransferController {

    private final PixTransferUseCase pixTransferUseCase;

    public PixTransferController(PixTransferUseCase pixTransferUseCase){
        this.pixTransferUseCase = pixTransferUseCase;
    }

    @PostMapping
    public ResponseEntity<String> transfer(
            @RequestHeader("X-Idempotency-Key") String idempotencyKey,
            @RequestBody PixTransferRequest request) {

            pixTransferUseCase.transfer(
                    request.fromWalletId(),
                    request.toWalletId(),
                    request.amount(),
                    idempotencyKey
            );

            return ResponseEntity.ok().build();

    }

}
