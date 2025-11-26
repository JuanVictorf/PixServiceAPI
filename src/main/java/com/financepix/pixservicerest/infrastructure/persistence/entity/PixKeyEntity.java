package com.financepix.pixservicerest.infrastructure.persistence.entity;

import com.financepix.pixservicerest.domain.model.PixKeyType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "pix_key")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PixKeyEntity {

    @Id
    private String id;

    @Column(name = "wallet_id", nullable = false)
    private String walletId;

    @Enumerated(EnumType.STRING)
    private PixKeyType type;

    @Column(nullable = false, unique = true)
    private String key;

}
