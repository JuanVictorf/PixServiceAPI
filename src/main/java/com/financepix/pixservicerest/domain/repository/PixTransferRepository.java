package com.financepix.pixservicerest.domain.repository;

import com.financepix.pixservicerest.domain.model.PixTransfer;

import java.util.Optional;

public interface PixTransferRepository {
    PixTransfer save(PixTransfer pixTransfer);

    Optional<PixTransfer> findByEndToEndId(String endToEndId);
}
