package com.financepix.pixservicerest.infrastructure.persistence.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name="idempotency_record")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class IdempotencyRecordEntity {

    @Id
    private String idempotencyKey;

    private String status;

    private String responseHash;

    private Instant createdAt;
}
