package com.aluracursos.Challenge_Literalura.repository;

import com.aluracursos.Challenge_Literalura.models.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AutorRepository extends JpaRepository<Autor, Long> {
    Optional<Autor> findByNombre(String nombre);

    @Query("SELECT a FROM Autor a WHERE (a.fallecimiento IS NULL OR a.fallecimiento > :anio) AND a.nacimiento <= :anio")
    List<Autor> findAutoresVivosEnAnio(@Param("anio") Integer anio);
}

