package com.financepix.pixservicerest.infrastructure.persistence.adapter;

import com.financepix.pixservicerest.domain.model.PixTransfer;
import com.financepix.pixservicerest.domain.repository.PixTransferRepository;
import com.financepix.pixservicerest.infrastructure.persistence.entity.PixTransferEntity;
import com.financepix.pixservicerest.infrastructure.persistence.repository.SpringDataPixTransferRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class PixTransferRepositoryAdapter implements PixTransferRepository {

    private final SpringDataPixTransferRepository springDataPixTransferRepository;

    public PixTransferRepositoryAdapter(SpringDataPixTransferRepository springDataPixTransferRepository){
        this.springDataPixTransferRepository = springDataPixTransferRepository;
    }

    @Override
    public PixTransfer save(PixTransfer pixTransfer){
        PixTransferEntity entity = new PixTransferEntity(
                pixTransfer.getId(),
                pixTransfer.getFromWalletId(),
                pixTransfer.getToWalletId(),
                pixTransfer.getAmount(),
                pixTransfer.getTimestamp(),
                pixTransfer.getEndToEndId(),
                pixTransfer.getStatus()
        );

        springDataPixTransferRepository.save(entity);

        return pixTransfer;

    }

    @Override
    public Optional<PixTransfer> findByEndToEndId(String endToEndId){
        return springDataPixTransferRepository.findByEndToEndId(endToEndId)
                .map(this::toDomain);
    }

    private PixTransferEntity toEntity(PixTransfer t) {
        return new PixTransferEntity(
                t.getId(),
                t.getFromWalletId(),
                t.getToWalletId(),
                t.getAmount(),
                t.getTimestamp(),
                t.getEndToEndId(),
                t.getStatus()
        );
    }

    private PixTransfer toDomain(PixTransferEntity e) {
        return new PixTransfer(
                e.getId(),
                e.getFromWalletId(),
                e.getToWalletId(),
                e.getAmount(),
                e.getTimestamp(),
                e.getEndToEndId(),
                e.getStatus()
        );
    }


}
