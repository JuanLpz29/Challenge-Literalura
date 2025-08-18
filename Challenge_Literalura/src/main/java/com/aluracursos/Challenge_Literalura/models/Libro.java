package com.aluracursos.Challenge_Literalura.models;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "libros")
@JsonIgnoreProperties(ignoreUnknown = true)
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonAlias("title")
    private String titulo;

    @Column(name = "idioma")
    private String idioma; // Ejemplo: "en,es,fr"

    @JsonAlias("download_count")
    private Integer numeroDescargas;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "autor_id")
    private Autor autor;

    public Libro() {
    }

    public Libro(String titulo, Autor autor, String idioma, Integer numeroDescargas) {
        this.titulo = titulo;
        this.autor = autor;
        this.idioma = idioma;
        this.numeroDescargas = numeroDescargas;
    }

    // Getters y setters
    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public List<String> getIdiomaList() {
        return idioma != null ? List.of(idioma.split(",")) : List.of();
    }

    public Integer getNumeroDescargas() {
        return numeroDescargas;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public void setIdiomaList(List<String> idiomas) {
        this.idioma = String.join(",", idiomas);
    }

    public void setNumeroDescargas(Integer numeroDescargas) {
        this.numeroDescargas = numeroDescargas;
    }

    @JsonAlias("languages")
    public void setIdiomasJson(List<String> idiomasJson) {
        setIdiomaList(idiomasJson);
    }

    @Transient
    @JsonAlias("authors")
    private List<Autor> autoresJson;
    public void setAutoresJson(List<Autor> autoresJson) {
        this.autoresJson = autoresJson;
        System.out.println("[DEBUG] setAutoresJson llamado. Lista: " + autoresJson);
        if (autoresJson != null && !autoresJson.isEmpty()) {
            this.autor = autoresJson.get(0);
            System.out.println("[DEBUG] Primer autor asignado: " + this.autor);
        } else {
            System.out.println("[DEBUG] Lista de autores vacía o null, no se asigna autor.");
        }
    }

    @Override
    public String toString() {
        return "\n" + //
                "###LITERALURA###" +
                "\nTítulo: " + titulo +
                "\n Autor: " + autor +
                "\n Idioma(s): " + String.join(", ", getIdiomaList()) +
                "\n Descargas: " + numeroDescargas;
    }
}
