package com.aluracursos.Challenge_Literalura.dto;

import com.aluracursos.Challenge_Literalura.models.Autor;
import com.aluracursos.Challenge_Literalura.models.Libro;


public class LibroMapper {

    public static Libro mapToEntity(LibroDto dto) {
        Autor autor = null;
        if (dto.getAutores() != null && !dto.getAutores().isEmpty()) {
            AutorDto autorDTO = dto.getAutores().get(0);
            autor = new Autor(autorDTO.getNombre(), autorDTO.getNacimiento(), autorDTO.getFallecimiento());
        }

        String idioma = (dto.getIdiomas() != null) ? String.join(",", dto.getIdiomas()) : null;

        return new Libro(dto.getTitulo(), autor, idioma, dto.getNumeroDescargas());
    }
}
