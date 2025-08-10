package com.challenge.ms.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;

import com.challenge.ms.model.Prestamo;

import reactor.core.publisher.Flux;

public interface IPrestamoRepository extends ReactiveCrudRepository<Prestamo, Long> {
    Flux<Prestamo> findAllByOrderByFechaPrestamoDesc();
}