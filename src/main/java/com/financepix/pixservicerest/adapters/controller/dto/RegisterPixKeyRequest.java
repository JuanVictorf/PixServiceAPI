package com.financepix.pixservicerest.adapters.controller.dto;

import com.financepix.pixservicerest.domain.model.PixKeyType;

public record RegisterPixKeyRequest(
        PixKeyType type,
        String key
) {
}
