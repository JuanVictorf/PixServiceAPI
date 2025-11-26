package com.financepix.pixservicerest.infrastructure.persistence.repository;

import com.financepix.pixservicerest.infrastructure.persistence.entity.PixTransferEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringDataPixTransferRepository extends JpaRepository<PixTransferEntity, String> {

    Optional<PixTransferEntity> findByEndToEndId(String endToEndId);

}
