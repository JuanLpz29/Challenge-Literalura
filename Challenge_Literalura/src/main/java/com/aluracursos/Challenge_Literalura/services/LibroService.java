package com.aluracursos.Challenge_Literalura.services;

import com.aluracursos.Challenge_Literalura.models.Autor;
import com.aluracursos.Challenge_Literalura.models.Libro;
import com.aluracursos.Challenge_Literalura.repository.AutorRepository;
import com.aluracursos.Challenge_Literalura.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LibroService {

    @Autowired
    private LibroRepository libroRepository;

    @Autowired
    private AutorRepository autorRepository;

public Libro guardarLibro(Libro libro) {
    Optional<Libro> existente = libroRepository.findByTitulo(libro.getTitulo());
    if (existente.isPresent()) {
        System.out.println("El libro ya está registrado.");
        return existente.get();
    }

    Autor autor = libro.getAutor();
    if (autor != null) {
        Optional<Autor> existenteAutor = autorRepository.findByNombre(autor.getNombre());
        if (existenteAutor.isPresent()) {
            libro.setAutor(existenteAutor.get());
        } else {
            autorRepository.save(autor); // Esto guarda el autor
        }
    } else {
        System.out.println("El libro no tiene autor asignado.");
    }

    return libroRepository.save(libro);
    }

}
