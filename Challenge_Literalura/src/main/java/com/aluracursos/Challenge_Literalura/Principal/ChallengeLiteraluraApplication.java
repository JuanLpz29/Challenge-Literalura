package com.aluracursos.Challenge_Literalura.Principal;

import com.aluracursos.Challenge_Literalura.models.MenuInteractivo;
import com.aluracursos.Challenge_Literalura.repository.LibroRepository;
import com.aluracursos.Challenge_Literalura.services.GutendexClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class ChallengeLiteraluraApplication implements CommandLineRunner {

	@Autowired
	private GutendexClient client;

	@Autowired
	private LibroRepository libroRepository;

	public static void main(String[] args) {
		SpringApplication.run(ChallengeLiteraluraApplication.class, args);
	}

	@Override
	public void run(String... args) {
		MenuInteractivo menu = new MenuInteractivo(client, libroRepository);
		menu.mostrar();
	}

}
