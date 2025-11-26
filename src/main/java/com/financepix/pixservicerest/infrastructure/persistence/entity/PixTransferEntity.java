package com.financepix.pixservicerest.infrastructure.persistence.entity;

import com.financepix.pixservicerest.domain.model.PixTransferStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "pix_transfer")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PixTransferEntity {

    @Id
    private String id;

    private String fromWalletId;

    private String toWalletId;

    private BigDecimal amount;

    private Instant timestamp;

    private String endToEndId;

    @Enumerated(EnumType.STRING)
    private PixTransferStatus status;
}
