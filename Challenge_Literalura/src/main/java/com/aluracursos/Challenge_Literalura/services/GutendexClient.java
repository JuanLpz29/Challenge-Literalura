package com.aluracursos.Challenge_Literalura.services;

import com.aluracursos.Challenge_Literalura.dto.LibroDto;
import com.aluracursos.Challenge_Literalura.models.Libro;
import com.aluracursos.Challenge_Literalura.models.ResultadoBusqueda;
import com.aluracursos.Challenge_Literalura.dto.LibroMapper;
import com.aluracursos.Challenge_Literalura.tools.ApiConstants;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Service
public class GutendexClient {


    private final HttpClient client = HttpClient.newBuilder()
            .followRedirects(HttpClient.Redirect.NORMAL)
            .build();

    private final ObjectMapper mapper = new ObjectMapper();

    public List<Libro> buscarLibrosPorTitulo(String titulo) {
        try {
            String url = ApiConstants.API_URL + URLEncoder.encode(titulo, StandardCharsets.UTF_8);
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                ResultadoBusqueda resultado = mapper.readValue(response.body(), ResultadoBusqueda.class);
                List<Libro> libros = resultado.getResults();
                return libros;
            } else {
                throw new RuntimeException("Error en la solicitud: " + response.statusCode());
            }

        } catch (IOException | InterruptedException e) {
            System.out.println("Error al conectar con Gutendex: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al conectar con Gutendex: " + e.getMessage(), e);
        }
    }
}

