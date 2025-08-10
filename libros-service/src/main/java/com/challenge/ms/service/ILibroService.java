package com.challenge.ms.service;

import java.util.List;

import com.challenge.ms.dto.GenericApiResponse;
import com.challenge.ms.model.Libro;

public interface ILibroService {
	public GenericApiResponse<Libro> guardarLibro(Libro libro);
	public GenericApiResponse<Libro> actualizarDisponibilidad(Long id, boolean estado);
	public GenericApiResponse<Libro> buscarPorId(Long id);
	public List<Libro> listarTodos();
}
