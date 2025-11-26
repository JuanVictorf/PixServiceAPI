package com.financepix.pixservicerest.application.usecase;

import com.financepix.pixservicerest.domain.model.WebhookEvent;

import java.time.Instant;

public interface ProcessWebhookUseCase {

    void process(String eventId, String endToEndId, String eventType, Instant occurredAt);
}
