package com.example.literalura;

import com.example.literalura.principal.Principal;
import com.example.literalura.repository.AutorRepository;
import com.example.literalura.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.github.cdimascio.dotenv.Dotenv;

@SpringBootApplication
public class LiteraluraApplication implements CommandLineRunner {

	@Autowired
	private LibroRepository libroRepository;
	@Autowired
	private AutorRepository autorRepository;

	public static void main(String[] args) {
		Dotenv dotenv = Dotenv.configure().directory(System.getProperty("user.dir")).load();
		System.setProperty("DB_HOST", dotenv.get("DB_HOST") != null ? dotenv.get("DB_HOST") : "localhost");
		System.setProperty("DB_PORT", dotenv.get("DB_PORT") != null ? dotenv.get("DB_PORT") : "5432");
		System.setProperty("DB_NAME", dotenv.get("DB_NAME") != null ? dotenv.get("DB_NAME") : "literalura");
		System.setProperty("DB_USER", dotenv.get("DB_USER") != null ? dotenv.get("DB_USER") : "postgres");
		System.setProperty("DB_PASSWORD", dotenv.get("DB_PASSWORD") != null ? dotenv.get("DB_PASSWORD") : "postgres");
		SpringApplication.run(LiteraluraApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Principal principal = new Principal(libroRepository, autorRepository);
		principal.muestraElMenu();
	}
}
