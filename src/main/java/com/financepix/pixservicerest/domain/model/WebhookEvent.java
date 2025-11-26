package com.financepix.pixservicerest.domain.model;

import java.time.Instant;

public class WebhookEvent {

    private final String eventId;
    private final String endToEndId;
    private final String eventType;
    private final Instant occurredAt;

    public WebhookEvent(String eventId, String endToEndId, String eventType, Instant occurredAt) {

        if(eventId == null || eventId.isBlank()){
            throw new IllegalArgumentException("eventId is required");
        }

        this.eventId = eventId;
        this.endToEndId = endToEndId;
        this.eventType = eventType;
        this.occurredAt = occurredAt;
    }

    public String getEventId() {
        return eventId;
    }

    public String getEndToEndId() {
        return endToEndId;
    }

    public String getEventType() {
        return eventType;
    }

    public Instant getOccurredAt() {
        return occurredAt;
    }
}
