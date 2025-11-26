package com.financepix.pixservicerest.application.service;

import com.financepix.pixservicerest.application.usecase.RegisterPixKeyUseCase;
import com.financepix.pixservicerest.domain.model.PixKey;
import com.financepix.pixservicerest.domain.model.PixKeyType;
import com.financepix.pixservicerest.domain.repository.PixKeyRepository;
import com.financepix.pixservicerest.domain.repository.WalletRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;


import java.util.Optional;
import java.util.UUID;

@Log4j2
@Service
public class RegisterPixKeyService implements RegisterPixKeyUseCase {

    private final WalletRepository walletRepository;
    private final PixKeyRepository pixKeyRepository;

    public RegisterPixKeyService(WalletRepository walletRepository,
                                 PixKeyRepository pixKeyRepository){
        this.walletRepository = walletRepository;
        this.pixKeyRepository = pixKeyRepository;
    }

    @Override
    public PixKey register(String walletId, PixKeyType type, String key){
        walletRepository.findById(walletId)
                .orElseThrow(() -> new RuntimeException("Wallet not found."));

        if(pixKeyRepository.existsByWalletIdAndType(walletId, type)){
            throw new RuntimeException("The type for the walletId already exists");
        }

        validateKey(type, key);

        if(pixKeyRepository.existsByKey(key)){
            throw new RuntimeException("Key already exists.");
        }

        PixKey pixkey = new PixKey(
                UUID.randomUUID().toString(),
                walletId,
                type,
                key
        );

        PixKey saved = pixKeyRepository.save(pixkey);

        log.info("PixKey registered with key: {}, for walletId: {}", key, walletId);

        return saved;

    }

    private void validateKey(PixKeyType type, String key){

        Optional.ofNullable(type)
                .orElseThrow(() -> new RuntimeException("Type is required."));

        switch (type) {
            case EMAIL -> {
                if (!key.contains("@")) {
                    throw new RuntimeException("Invalid email.");
                }
            }
            case PHONE -> {
                if (!key.matches("\\+?[0-9]{10,15}")) {
                    throw new RuntimeException("Invalid phone number.");
                }
            }
            case EVP -> {
                if (!key.matches("^[0-9a-fA-F\\-]{8,36}$")) {
                    throw new RuntimeException("Invalid EVP.");
                }
            }
            default -> {
                throw new RuntimeException("Invalid key type.");
            }
        }
    }

}
