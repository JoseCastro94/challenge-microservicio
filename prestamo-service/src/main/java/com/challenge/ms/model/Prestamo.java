package com.challenge.ms.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import java.time.Instant;

@Table("prestamo")
public class Prestamo {
    @Id
    @Column("id_prestamo")
    private Long idPrestamo;

    @Column("id_libro")
    private Long idLibro;

    private String lector;

    @Column("fecha_prestamo")
    private Instant fechaPrestamo;

    @Column("fecha_devolucion")
    private Instant fechaDevolucion;
    
	public Prestamo(Long idPrestamo, Long idLibro, String lector, Instant fechaPrestamo, Instant fechaDevolucion) {
		super();
		this.idPrestamo = idPrestamo;
		this.idLibro = idLibro;
		this.lector = lector;
		this.fechaPrestamo = fechaPrestamo;
		this.fechaDevolucion = fechaDevolucion;
	}
	public Long getIdPrestamo() {
		return idPrestamo;
	}
	public void setIdPrestamo(Long idPrestamo) {
		this.idPrestamo = idPrestamo;
	}
	public Long getIdLibro() {
		return idLibro;
	}
	public void setIdLibro(Long idLibro) {
		this.idLibro = idLibro;
	}
	public String getLector() {
		return lector;
	}
	public void setLector(String lector) {
		this.lector = lector;
	}
	public Instant getFechaPrestamo() {
		return fechaPrestamo;
	}
	public void setFechaPrestamo(Instant fechaPrestamo) {
		this.fechaPrestamo = fechaPrestamo;
	}
	public Instant getFechaDevolucion() {
		return fechaDevolucion;
	}
	public void setFechaDevolucion(Instant fechaDevolucion) {
		this.fechaDevolucion = fechaDevolucion;
	}
}
