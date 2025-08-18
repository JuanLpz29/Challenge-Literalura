package com.aluracursos.Challenge_Literalura.Principal;

import com.aluracursos.Challenge_Literalura.models.Libro;
import com.aluracursos.Challenge_Literalura.services.GutendexClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class ChallengeLiteraluraApplication implements CommandLineRunner {

    @Autowired
    private GutendexClient client;

    public static void main(String[] args) {
        SpringApplication.run(ChallengeLiteraluraApplication.class, args);
    }

    @Override
    public void run(String... args) {
        mostrarMenu();
    }

    private void mostrarMenu() {
        Scanner scanner = new Scanner(System.in);
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n📚 Bienvenido a LiterAlura");
            System.out.println("1 - Buscar libros por título");
            System.out.println("0 - Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {
                    case 1 -> buscarLibros(scanner);
                    case 0 -> System.out.println("👋 ¡Gracias por usar LiterAlura!");
                    default -> System.out.println("❌ Opción inválida. Intente nuevamente.");
                }

            } catch (NumberFormatException e) {
                System.out.println("⚠️ Entrada no válida. Ingrese un número.");
            }
        }

        scanner.close();
    }

    private void buscarLibros(Scanner scanner) {
        System.out.print("🔍 Ingrese el título del libro a buscar: ");
        String titulo = scanner.nextLine();

        try {
            List<Libro> libros = client.buscarLibrosPorTitulo(titulo);

            if (libros.isEmpty()) {
                System.out.println("📭 No se encontraron libros con ese título.");
            } else {
                System.out.println("\n📖 Resultados encontrados:");
                libros.forEach(System.out::println);
            }

        } catch (Exception e) {
            System.out.println("❌ Error al buscar libros: " + e.getMessage());
        }
    }
}
