package com.challenge.ms.controller;

import com.challenge.ms.dto.GenericApiResponse;
import com.challenge.ms.dto.PrestarLibroRequestDTO;
import com.challenge.ms.model.Prestamo;
import com.challenge.ms.service.IPrestamoService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/prestamo")
public class PrestamoController {

    private final IPrestamoService prestamoService;

    public PrestamoController(IPrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    @PostMapping("/prestar")
    public Mono<ResponseEntity<GenericApiResponse<Prestamo>>> prestar(@RequestBody PrestarLibroRequestDTO request) {
        return prestamoService.prestarLibro(request.idLibro(), request.lector())
                .map(ResponseEntity::ok);
    }

    @PostMapping("/devolver/{id}")
    public Mono<ResponseEntity<GenericApiResponse<Prestamo>>> devolver(@PathVariable Long id) {
        return prestamoService.devolverLibro(id)
                      .map(ResponseEntity::ok);
    }

    @GetMapping
    public Flux<Prestamo> listar() {
        return prestamoService.listarPrestamos();
    }
}