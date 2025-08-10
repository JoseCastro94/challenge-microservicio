package com.challenge.ms;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;

import com.challenge.ms.constants.ConstantesApp;
import com.challenge.ms.dto.GenericApiResponse;
import com.challenge.ms.exception.DataNotFoundException;
import com.challenge.ms.model.Libro;
import com.challenge.ms.repository.ILibroRepository;
import com.challenge.ms.service.impl.LibroServiceImpl;

@SpringBootTest
class LibrosServiceApplicationTests {

	@Mock
	private ILibroRepository libroRepository;

	@InjectMocks
	private LibroServiceImpl libroService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void guardarLibro_sinDuplicado_retornaGuardado() {
		Libro nuevo = new Libro();
		nuevo.setId(1L);
		nuevo.setTitulo("Cien años de soledad");

		when(libroRepository.findAll()).thenReturn(List.of());
		when(libroRepository.save(nuevo)).thenReturn(nuevo);

		GenericApiResponse<Libro> response = libroService.guardarLibro(nuevo);

		assertEquals(ConstantesApp.CODIGO_OK, response.getCodigoRespuesta());
		assertEquals(nuevo, response.getData());
	}

	@Test
	void guardarLibro_conTituloDuplicado_retornaError() {
		Libro existente = new Libro();
		existente.setId(1L);
		existente.setTitulo("Cien años de soledad");
		existente.setAutor("Gabriel García Márquez");

		Libro nuevo = new Libro();
		nuevo.setId(2L);
		nuevo.setTitulo("1984");
		nuevo.setAutor("George Orwell");
		
		when(libroRepository.findAll()).thenReturn(List.of(existente));

		GenericApiResponse<Libro> response = libroService.guardarLibro(nuevo);

		assertEquals(ConstantesApp.CODIGO_ERROR, response.getCodigoRespuesta());
		assertNull(response.getData());
	}

    @Test
    void buscarPorId_existente_retornaLibro() {
        Long id = 1L;
        Libro libro = new Libro();
        libro.setId(id);
        libro.setTitulo("Cien años de soledad");
        libro.setAutor("Gabriel García Márquez");
        libro.setDisponible(true);

        when(libroRepository.findById(id)).thenReturn(Optional.of(libro));

        GenericApiResponse<Libro> response = libroService.buscarPorId(id);

        assertEquals(ConstantesApp.CODIGO_OK, response.getCodigoRespuesta());
        assertEquals(libro, response.getData());
    }

	@Test
	void buscarPorId_noExistente_lanzaExcepcion() {
		when(libroRepository.findById(99L)).thenReturn(Optional.empty());

		assertThrows(DataNotFoundException.class, () -> libroService.buscarPorId(99L));
	}

	@Test
	void actualizarDisponibilidad_existente_actualizaYRetorna() {
		Libro libro = new Libro();
		libro.setId(1L);
		libro.setTitulo("Test");
		libro.setDisponible(true);

		when(libroRepository.findById(1L)).thenReturn(Optional.of(libro));
		when(libroRepository.save(any())).thenReturn(libro);

		GenericApiResponse<Libro> response = libroService.actualizarDisponibilidad(1L, false);
		assertFalse(response.getData().isDisponible());
	}

	@Test
	void listarTodosOrdenadoPorTitulo() {
		Libro a = new Libro();
		a.setTitulo("Cien años de soledad");
		a.setAutor("Gabriel García Márquez");

		Libro b = new Libro();
		b.setTitulo("1984");
		b.setAutor("George Orwell");

		when(libroRepository.findAll()).thenReturn(Arrays.asList(b, a));

		List<Libro> resultado = libroService.listarTodos();

		assertEquals("Cien años de soledad", resultado.get(0).getTitulo());
		assertEquals("Gabriel García Márquez", resultado.get(1).getTitulo());
	}
}
