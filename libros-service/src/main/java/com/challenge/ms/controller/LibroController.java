package com.challenge.ms.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.challenge.ms.dto.GenericApiResponse;
import com.challenge.ms.model.Libro;
import com.challenge.ms.service.ILibroService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/libros")
public class LibroController {

    private final ILibroService libroService;

    public LibroController(ILibroService libroService) {
        this.libroService = libroService;
    }
    
    @GetMapping
    public ResponseEntity<List<Libro>> listarTodos() {
        return ResponseEntity.ok(libroService.listarTodos());
    }

    @PostMapping
    public ResponseEntity<GenericApiResponse<Libro>> guardar(@Valid @RequestBody Libro libro) {
        GenericApiResponse<Libro> response = libroService.guardarLibro(libro);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping("/{id}/disponibilidad")
    public ResponseEntity<GenericApiResponse<Libro>> actualizarDisponibilidad(
            @PathVariable Long id,
            @RequestParam boolean estado) {
        GenericApiResponse<Libro> response = libroService.actualizarDisponibilidad(id, estado);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GenericApiResponse<Libro>> buscarPorId(@PathVariable Long id) {
        GenericApiResponse<Libro> response = libroService.buscarPorId(id);
        return ResponseEntity.ok(response);
    }
}