package com.financepix.pixservicerest.adapters.controller.dto;

import java.time.Instant;

public record WebhookEventRequest(
        String eventId,
        String endToEndId,
        String eventType,
        Instant occurredAt
) {
}
