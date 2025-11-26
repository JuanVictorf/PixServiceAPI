package com.financepix.pixservicerest.domain.repository;

import com.financepix.pixservicerest.domain.model.WebhookEvent;

public interface WebhookEventRepository {

    boolean exists(String eventId);

    void save(WebhookEvent webhookEvent);
}
