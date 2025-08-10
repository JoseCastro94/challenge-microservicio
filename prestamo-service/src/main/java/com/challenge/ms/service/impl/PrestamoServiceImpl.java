package com.challenge.ms.service.impl;

import java.time.Instant;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.challenge.ms.config.PropertiesExternos;
import com.challenge.ms.constants.ConstantesApp;
import com.challenge.ms.dto.GenericApiResponse;
import com.challenge.ms.model.Libro;
import com.challenge.ms.model.Prestamo;
import com.challenge.ms.repository.IPrestamoRepository;
import com.challenge.ms.service.IPrestamoService;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class PrestamoServiceImpl implements IPrestamoService {

	private final PropertiesExternos propertiesExternos;
	private final IPrestamoRepository prestamoRepository;
	private final WebClient webClient;

	public PrestamoServiceImpl(IPrestamoRepository prestamoRepository, WebClient.Builder builder,
			PropertiesExternos props, PropertiesExternos propertiesExternos) {
		this.prestamoRepository = prestamoRepository;
		this.webClient = builder.baseUrl(props.getLibrosServiceUrl()).build();
		this.propertiesExternos = propertiesExternos;
	}

	@Override
	public Mono<GenericApiResponse<Prestamo>> prestarLibro(Long libroId, String lector) {
	    return webClient.get()
	        .uri("/api/libros/{id}", libroId)
	        .retrieve()
	        .onStatus(
	            status -> status.is4xxClientError() || status.is5xxServerError(),
	            clientResponse -> clientResponse.bodyToMono(String.class)
	                .flatMap(errorMsg -> Mono.error(new RuntimeException("No se pudo encontrar datos del libro")))
	        )
	        .bodyToMono(new ParameterizedTypeReference<GenericApiResponse<Libro>>() {})
	        .flatMap(libroResp -> {
	            Libro libro = libroResp.getData();
	            if (!libro.disponible()) {
	                return Mono.just(new GenericApiResponse<Prestamo>("El libro ya ha sido prestado", ConstantesApp.CODIGO_ERROR));
	            }

	            return webClient.put()
	                .uri("/api/libros/{id}/disponibilidad?estado=false", libroId)
	                .retrieve()
	                .toBodilessEntity()
	                .then(Mono.just(new Prestamo(null, libroId, lector, Instant.now(), null)))
	                .flatMap(prestamoRepository::save)
	                .map(p -> new GenericApiResponse<>("Préstamo realizado", p, ConstantesApp.CODIGO_OK));
	        })
	        .onErrorResume(e -> Mono.just(new GenericApiResponse<Prestamo>(e.getMessage(), ConstantesApp.CODIGO_ERROR)));
	}

	@Override
	public Mono<GenericApiResponse<Prestamo>> devolverLibro(Long prestamoId) {
		return prestamoRepository.findById(prestamoId).flatMap(item -> {
			if (item.getFechaDevolucion() != null) {
				return Mono
						.just(new GenericApiResponse<Prestamo>("Préstamo ya fue devuelto", ConstantesApp.CODIGO_ERROR));
			}

			item.setFechaDevolucion(Instant.now());

			return prestamoRepository.save(item)
					.flatMap(saved -> webClient.put()
							.uri("/api/libros/{id}/disponibilidad?estado=true", saved.getIdLibro()).retrieve()
							.toBodilessEntity()
							.thenReturn(new GenericApiResponse<>("Libro devuelto", saved, ConstantesApp.CODIGO_OK)));
		}).defaultIfEmpty(new GenericApiResponse<Prestamo>("Préstamo " + prestamoId + " no encontrado",
				ConstantesApp.CODIGO_ERROR)).onErrorResume(
						e -> Mono.just(new GenericApiResponse<Prestamo>(e.getMessage(), ConstantesApp.CODIGO_ERROR)));
	}

	@Override
	public Flux<Prestamo> listarPrestamos() {
		return prestamoRepository.findAllByOrderByFechaPrestamoDesc();
	}
}
