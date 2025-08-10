package com.challenge.ms.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.challenge.ms.constants.ConstantesApp;
import com.challenge.ms.dto.GenericApiResponse;
import com.challenge.ms.exception.DataNotFoundException;
import com.challenge.ms.model.Libro;
import com.challenge.ms.repository.ILibroRepository;
import com.challenge.ms.service.ILibroService;

@Service
public class LibroServiceImpl implements ILibroService {

	private final ILibroRepository libroRepository;

	public LibroServiceImpl(ILibroRepository libroRepository) {
		this.libroRepository = libroRepository;
	}

	@Override
	public GenericApiResponse<Libro> guardarLibro(Libro libro) {
		boolean existeDuplicado = libroRepository.findAll().stream()
				.anyMatch(item -> item.getTitulo().equalsIgnoreCase(libro.getTitulo()) && !item.getId().equals(libro.getId()));

		if (existeDuplicado) {
			return new GenericApiResponse<>("Ya existe un libro con el mismo título", ConstantesApp.CODIGO_ERROR);
		}

		Libro guardado = libroRepository.save(libro);
		return new GenericApiResponse<>("Libro guardado con éxito", guardado, ConstantesApp.CODIGO_OK);
	}

	@Override
	public GenericApiResponse<Libro> actualizarDisponibilidad(Long id, boolean estado) {
		Libro libro = libroRepository.findById(id).orElseThrow(() -> new DataNotFoundException("Libro no encontrado"));

		libro.setDisponible(estado);
		Libro actualizado = libroRepository.save(libro);

		return new GenericApiResponse<>("Disponibilidad actualizada", actualizado, ConstantesApp.CODIGO_OK);
	}

	@Override
	public GenericApiResponse<Libro> buscarPorId(Long id) {
		Libro libro = libroRepository.findById(id).orElseThrow(() -> new DataNotFoundException("Libro no encontrado"));

		return new GenericApiResponse<>("Libro encontrado", libro, ConstantesApp.CODIGO_OK);
	}

	@Override
	public List<Libro> listarTodos() {
		return libroRepository.findAll().stream()
				.sorted((item1, item2) -> item1.getTitulo().compareToIgnoreCase(item2.getTitulo())).toList();
	}
}
