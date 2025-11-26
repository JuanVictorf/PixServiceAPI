package com.financepix.pixservicerest.infrastructure.persistence.repository;

import com.financepix.pixservicerest.infrastructure.persistence.entity.WebhookEventEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataWebhookEventRepository extends JpaRepository<WebhookEventEntity, String> {
}
