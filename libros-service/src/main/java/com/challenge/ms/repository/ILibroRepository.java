package com.challenge.ms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.challenge.ms.model.Libro;

@Repository
public interface ILibroRepository extends JpaRepository<Libro, Long> {
}