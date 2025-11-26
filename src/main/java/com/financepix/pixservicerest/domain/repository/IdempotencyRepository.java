package com.financepix.pixservicerest.domain.repository;

public interface IdempotencyRepository {

    boolean exists(String key);

    void register(String key);
}
