package com.aluracursos.Challenge_Literalura.models;

import com.aluracursos.Challenge_Literalura.repository.AutorRepository;
import com.aluracursos.Challenge_Literalura.repository.LibroRepository;
import com.aluracursos.Challenge_Literalura.services.GutendexClient;
import com.aluracursos.Challenge_Literalura.services.LibroService;

import java.util.List;
import java.util.Scanner;

public class MenuInteractivo {

    private final GutendexClient client;
    private final LibroRepository libroRepository;
    private final LibroService libroService;
    private final AutorRepository autorRepository;
    private final Scanner scanner = new Scanner(System.in);

    public MenuInteractivo(GutendexClient client, LibroRepository libroRepository, LibroService libroService,
            AutorRepository autorRepository) {
        this.client = client;
        this.libroRepository = libroRepository;
        this.libroService = libroService;
        this.autorRepository = autorRepository;
    }

    public void mostrar() {
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n Bienvenido a LiterAlura");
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
                    case 4 -> listarAutoresVivosEnAnio();
                    case 5 -> listarLibrosPorIdioma();
                    case 0 -> System.out.println("¡Gracias por usar LiterAlura!");
                    default -> System.out.println("Opción inválida. Intente nuevamente.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Entrada no válida. Ingrese un número.");
            }
        }

        scanner.close();
    }

    private void buscarLibros() {
        System.out.print("Ingrese el título del libro a buscar: ");
        String titulo = scanner.nextLine();

        try {
            List<Libro> libros = client.buscarLibrosPorTitulo(titulo);

            if (libros.isEmpty()) {
                System.out.println("No se encontraron libros con ese título.");
            } else {
                Libro libro = libros.get(0); // Puedes mostrar opciones si hay más
                libro.setId(null); // Forzar a que Hibernate lo trate como nuevo
                Libro libroGuardado = libroService.guardarLibro(libro);
                System.out.println("Autor detectado: " + libro.getAutor());
                System.out.println(" Libro guardado exitosamente:\n" + libroGuardado);

            }

        } catch (Exception e) {
            System.out.println(" Error al buscar libros: " + e.getMessage());
        }
    }

    private void listarLibrosRegistrados() {
        List<Libro> libros = libroRepository.findAll();

        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados.");
        } else {
            System.out.println("\nLibros registrados:");
            libros.forEach(System.out::println);
        }
    }

    private void listarAutoresRegistrados() {
        List<Autor> autores = autorRepository.findAll();

        if (autores.isEmpty()) {
            System.out.println("No hay autores registrados.");
        } else {
            System.out.println("\nAutores registrados:");
            autores.forEach(a -> System.out.println(
                    a.getNombre() + " (" +
                            (a.getNacimiento() != null ? a.getNacimiento() : "¿?") + " - " +
                            (a.getFallecimiento() != null ? a.getFallecimiento() : "vivo") + ")"));
        }
    }

    private void listarAutoresVivosEnAnio() {
        System.out.print("Ingrese el año a consultar: ");
        try {
            int año = Integer.parseInt(scanner.nextLine());
            List<Autor> vivos = autorRepository.findAutoresVivosEnAnio(año);

            if (vivos.isEmpty()) {
                System.out.println("No se encontraron autores vivos en ese año.");
            } else {
                System.out.println("\nAutores vivos en " + año + ":");
                vivos.forEach(a -> System.out.println(a.getNombre()));
            }

        } catch (NumberFormatException e) {
            System.out.println("Año inválido.");
        }
    }

    private void listarLibrosPorIdioma() {
        System.out.print("Ingrese el código de idioma (ej: en, es, fr): ");
        String idioma = scanner.nextLine();

        List<Libro> libros = libroRepository.findByIdiomaContaining(idioma);

        if (libros.isEmpty()) {
            System.out.println("No hay libros en ese idioma.");
        } else {
            System.out.println("\nLibros en idioma '" + idioma + "':");
            libros.forEach(System.out::println);
        }
    }
}
