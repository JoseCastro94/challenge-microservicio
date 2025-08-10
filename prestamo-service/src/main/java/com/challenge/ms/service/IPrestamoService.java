package com.challenge.ms.service;

import com.challenge.ms.dto.GenericApiResponse;
import com.challenge.ms.model.Prestamo;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IPrestamoService {
	 public Mono<GenericApiResponse<Prestamo>> prestarLibro(Long libroId, String lector);
	 public Mono<GenericApiResponse<Prestamo>> devolverLibro(Long prestamoId);
	 public Flux<Prestamo> listarPrestamos();
}
