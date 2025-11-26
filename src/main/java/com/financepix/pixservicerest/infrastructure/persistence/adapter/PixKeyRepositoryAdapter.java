package com.financepix.pixservicerest.infrastructure.persistence.adapter;

import com.financepix.pixservicerest.domain.model.PixKey;
import com.financepix.pixservicerest.domain.model.PixKeyType;
import com.financepix.pixservicerest.domain.repository.PixKeyRepository;
import com.financepix.pixservicerest.infrastructure.persistence.entity.PixKeyEntity;
import com.financepix.pixservicerest.infrastructure.persistence.repository.SpringDataPixKeyRepository;
import org.springframework.stereotype.Component;


@Component
public class PixKeyRepositoryAdapter implements PixKeyRepository {

    private final SpringDataPixKeyRepository springDataPixKeyRepository;

    public PixKeyRepositoryAdapter(SpringDataPixKeyRepository springDataPixKeyRepository){
        this.springDataPixKeyRepository = springDataPixKeyRepository;
    }

    @Override
    public PixKey save(PixKey pixKey){
        PixKeyEntity entity = new PixKeyEntity(
                pixKey.getId(),
                pixKey.getWalletId(),
                pixKey.getType(),
                pixKey.getKey()
        );

        PixKeyEntity saved = springDataPixKeyRepository.save(entity);

        return new PixKey(
                saved.getId(),
                saved.getWalletId(),
                saved.getType(),
                saved.getKey()
        );
    }

    @Override
    public boolean existsByKey(String key){
        return springDataPixKeyRepository.existsByKey(key);
    }

    @Override
    public boolean existsByWalletIdAndType(String walletId, PixKeyType type){
        return springDataPixKeyRepository.existsByWalletIdAndType(walletId, type);
    }

}
