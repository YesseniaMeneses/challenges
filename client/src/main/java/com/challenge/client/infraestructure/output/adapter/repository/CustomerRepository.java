package com.challenge.client.infraestructure.output.adapter.repository;

import com.challenge.client.infraestructure.output.adapter.repository.entity.CustomerEntity;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Repository
public interface CustomerRepository extends R2dbcRepository<CustomerEntity, UUID> {

    Mono<CustomerEntity> findByIdentification(String identification);

    Flux<CustomerEntity> findAllByStatusTrue();

    Mono<CustomerEntity> findByIdentificationAndStatusTrue(String identification);
}
