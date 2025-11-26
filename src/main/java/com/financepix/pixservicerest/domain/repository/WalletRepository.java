package com.financepix.pixservicerest.domain.repository;

import com.financepix.pixservicerest.domain.model.Wallet;

import java.util.Optional;

public interface WalletRepository {

    Wallet save(Wallet wallet);

    Optional<Wallet> findById(String id);

    Optional<Wallet> findByIdForUpdate(String id);

}
