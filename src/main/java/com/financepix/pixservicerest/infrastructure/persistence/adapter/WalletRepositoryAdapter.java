package com.financepix.pixservicerest.infrastructure.persistence.adapter;

import com.financepix.pixservicerest.domain.model.Wallet;
import com.financepix.pixservicerest.domain.repository.WalletRepository;
import com.financepix.pixservicerest.infrastructure.persistence.entity.WalletEntity;
import com.financepix.pixservicerest.infrastructure.persistence.repository.SpringDataWalletRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class WalletRepositoryAdapter implements WalletRepository {

    private final SpringDataWalletRepository springDataWalletRepository;

    public WalletRepositoryAdapter(SpringDataWalletRepository springDataWalletRepository){
        this.springDataWalletRepository = springDataWalletRepository;
    }

    @Override
    public Wallet save(Wallet wallet) {
        WalletEntity entity = new WalletEntity(wallet.getId(), wallet.getBalance());
        WalletEntity saved = springDataWalletRepository.save(entity);

        return new Wallet(saved.getId(), saved.getBalance());
    }

    @Override
    public Optional<Wallet> findById(String id) {
        return springDataWalletRepository.findByIdForUpdate(id)
                .map(wallet -> new Wallet(wallet.getId(), wallet.getBalance()));
    }

    @Override
    public Optional<Wallet> findByIdForUpdate(String id) {
        return springDataWalletRepository.findByIdForUpdate(id)
                .map(entity -> new Wallet(
                        entity.getId(),
                        entity.getBalance()
                ));
    }
}
