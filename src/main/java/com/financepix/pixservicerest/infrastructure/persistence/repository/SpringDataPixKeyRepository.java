package com.financepix.pixservicerest.infrastructure.persistence.repository;

import com.financepix.pixservicerest.domain.model.PixKeyType;
import com.financepix.pixservicerest.infrastructure.persistence.entity.PixKeyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataPixKeyRepository extends JpaRepository<PixKeyEntity, String> {

    boolean existsByKey(String key);

    boolean existsByWalletIdAndType(String walletId, PixKeyType type);

}
