package com.aluracursos.Challenge_Literalura.models;


import com.aluracursos.Challenge_Literalura.repository.LibroRepository;
import com.aluracursos.Challenge_Literalura.services.GutendexClient;

import java.util.List;
import java.util.Scanner;

public class MenuInteractivo {

    private final GutendexClient client;
    private final LibroRepository libroRepository;
    private final Scanner scanner = new Scanner(System.in);

    public MenuInteractivo(GutendexClient client, LibroRepository libroRepository) {
        this.client = client;
        this.libroRepository = libroRepository;
    }

    public void mostrar() {
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n📚 Bienvenido a LiterAlura");
            System.out.println("Elija la opción a través de su número:");
            System.out.println("1 - Buscar libro por título");
            System.out.println("2 - Listar libros registrados");
            System.out.println("3 - Listar autores registrados");
            System.out.println("4 - Listar autores vivos en un determinado año");
            System.out.println("5 - Listar libros por idioma");
            System.out.println("0 - Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {
                    case 1 -> buscarLibros();
                    case 2 -> listarLibrosRegistrados();
                    case 3 -> listarAutoresRegistrados();
                    case 4 -> listarAutoresVivos();
                    case 5 -> listarLibrosPorIdioma();
                    case 0 -> System.out.println("👋 ¡Gracias por usar LiterAlura!");
                    default -> System.out.println("❌ Opción inválida. Intente nuevamente.");
                }

            } catch (NumberFormatException e) {
                System.out.println("⚠️ Entrada no válida. Ingrese un número.");
            }
        }

        scanner.close();
    }

    private void buscarLibros() {
        System.out.print("🔍 Ingrese el título del libro a buscar: ");
        String titulo = scanner.nextLine();

        try {
            List<Libro> libros = client.buscarLibrosPorTitulo(titulo);

            if (libros.isEmpty()) {
                System.out.println("📭 No se encontraron libros con ese título.");
            } else {
                Libro libro = libros.get(0); // Solo el primero
                libroRepository.save(libro);
                System.out.println("✅ Libro guardado:");
                System.out.println(libro);
            }

        } catch (Exception e) {
            System.out.println("❌ Error al buscar libros: " + e.getMessage());
        }
    }

    private void listarLibrosRegistrados() {
        List<Libro> libros = libroRepository.findAll();

        if (libros.isEmpty()) {
            System.out.println("📭 No hay libros registrados.");
        } else {
            System.out.println("\n📚 Libros registrados:");
            libros.forEach(System.out::println);
        }
    }

    private void listarAutoresRegistrados() {
        System.out.println("👤 Autores registrados (funcionalidad pendiente)");
    }

    private void listarAutoresVivos() {
        System.out.print("📅 Ingrese el año a consultar: ");
        try {
            int año = Integer.parseInt(scanner.nextLine());
            System.out.println("👥 Autores vivos en " + año + " (funcionalidad pendiente)");
        } catch (NumberFormatException e) {
            System.out.println("⚠️ Año inválido.");
        }
    }

    private void listarLibrosPorIdioma() {
        System.out.print("🌐 Ingrese el código de idioma (ej: en, es, fr): ");
        String idioma = scanner.nextLine();

        List<Libro> libros = libroRepository.findByIdioma(idioma);

        if (libros.isEmpty()) {
            System.out.println("📭 No hay libros en ese idioma.");
        } else {
            System.out.println("\n📘 Libros en idioma '" + idioma + "':");
            libros.forEach(System.out::println);
        }
    }
}

