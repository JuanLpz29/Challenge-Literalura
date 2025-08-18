package com.aluracursos.Challenge_Literalura.dto;

import com.aluracursos.Challenge_Literalura.models.Libro;
import com.fasterxml.jackson.annotation.JsonAlias;
import java.util.List;

public class LibroDto {

    public Libro mapToEntity(LibroDto libroDto) {
        Libro libro = new Libro();
        // Map fields from libroDto to libro
        // Example:
        // libro.setTitle(libroDto.getTitle());
        // libro.setAuthor(libroDto.getAuthor());
        return libro;
    }
    @JsonAlias("title")
    private String titulo;

    @JsonAlias("languages")
    private List<String> idiomas;

    @JsonAlias("download_count")
    private Integer numeroDescargas;

    @JsonAlias("authors")
    private List<AutorDto> autores;

    // Getters y setters
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public List<String> getIdiomas() { return idiomas; }
    public void setIdiomas(List<String> idiomas) { this.idiomas = idiomas; }

    public Integer getNumeroDescargas() { return numeroDescargas; }
    public void setNumeroDescargas(Integer numeroDescargas) { this.numeroDescargas = numeroDescargas; }

    public List<AutorDto> getAutores() { return autores; }
    public void setAutores(List<AutorDto> autores) { this.autores = autores; }
}
