package com.financepix.pixservicerest.infrastructure.persistence.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name= "webhook_event")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WebhookEventEntity {

    @Id
    private String eventId;

    private String endToEndId;

    private String eventType;

    private Instant occurredAt;
}
