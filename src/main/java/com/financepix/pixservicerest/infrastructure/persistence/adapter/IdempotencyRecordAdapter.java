package com.financepix.pixservicerest.infrastructure.persistence.adapter;

import com.financepix.pixservicerest.domain.repository.IdempotencyRepository;
import com.financepix.pixservicerest.infrastructure.persistence.entity.IdempotencyRecordEntity;
import com.financepix.pixservicerest.infrastructure.persistence.repository.SpringDataIdempotencyRepository;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class IdempotencyRecordAdapter implements IdempotencyRepository {

    private final SpringDataIdempotencyRepository springDataIdempotencyRepository;

    public IdempotencyRecordAdapter(SpringDataIdempotencyRepository springDataIdempotencyRepository){
        this.springDataIdempotencyRepository = springDataIdempotencyRepository;
    }

    public boolean exists(String key){
        return springDataIdempotencyRepository.existsById(key);
    }

    public void register(String key){
        IdempotencyRecordEntity entity = new IdempotencyRecordEntity(
                key,
                "SUCCESS",
                null,
                Instant.now()
        );
        springDataIdempotencyRepository.save(entity);
    }
}
