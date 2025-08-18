package com.aluracursos.Challenge_Literalura.repository;

import com.aluracursos.Challenge_Literalura.models.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {
    List<Libro> findByIdiomaContaining(String idioma);
    Optional<Libro> findByTitulo(String titulo);

}
