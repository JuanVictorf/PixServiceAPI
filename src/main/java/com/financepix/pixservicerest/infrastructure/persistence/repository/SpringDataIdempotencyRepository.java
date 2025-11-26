package com.financepix.pixservicerest.infrastructure.persistence.repository;

import com.financepix.pixservicerest.infrastructure.persistence.entity.IdempotencyRecordEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataIdempotencyRepository extends JpaRepository<IdempotencyRecordEntity, String> {
}
