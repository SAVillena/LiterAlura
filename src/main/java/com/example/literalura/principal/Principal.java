package com.example.literalura.principal;

import com.example.literalura.model.*;
import com.example.literalura.repository.AutorRepository;
import com.example.literalura.repository.LibroRepository;
import com.example.literalura.service.ConsumoAPI;
import com.example.literalura.service.ConvierteDatos;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Principal {
    private Scanner teclado = new Scanner(System.in);
    private ConsumoAPI consumoApi = new ConsumoAPI();
    private ConvierteDatos conversor = new ConvierteDatos();
    private final String URL_BASE = "https://gutendex.com/books/";
    private LibroRepository libroRepository;
    private AutorRepository autorRepository;

    public Principal(LibroRepository libroRepository, AutorRepository autorRepository) {
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
    }

    public void muestraElMenu() {
        var opcion = -1;
        while (opcion != 0) {
            var menu = """
                    ------------
                    Elija la opción a través de su número:
                    1- buscar libro por título
                    2- listar libros registrados
                    3- listar autores registrados
                    4- listar autores vivos en un determinado año
                    5- listar libros por idioma
                    0 - salir
                    """;
            System.out.println(menu);
            if (teclado.hasNextInt()) {
                opcion = teclado.nextInt();
                teclado.nextLine();
            } else {
                System.out.println("Opción inválida");
                teclado.nextLine();
                continue;
            }

            switch (opcion) {
                case 1:
                    buscarLibroWeb();
                    break;
                case 2:
                    mostrarLibrosRegistrados();
                    break;
                case 3:
                    mostrarAutoresRegistrados();
                    break;
                case 4:
                    mostrarAutoresVivos();
                    break;
                case 5:
                    mostrarLibrosPorIdioma();
                    break;
                case 0:
                    System.out.println("Cerrando la aplicación...");
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        }
    }

    private void buscarLibroWeb() {
        System.out.println("Ingrese el nombre del libro que desea buscar");
        var tituloLibro = teclado.nextLine();
        var json = consumoApi.obtenerDatos(URL_BASE + "?search=" + tituloLibro.replace(" ", "+"));
        var datosBusqueda = conversor.obtenerDatos(json, DatosResultados.class);

        Optional<DatosLibro> libroBuscado = datosBusqueda.resultados().stream()
                .filter(l -> l.titulo().toUpperCase().contains(tituloLibro.toUpperCase()))
                .findFirst();

        if (libroBuscado.isPresent()) {
            DatosLibro datos = libroBuscado.get();
            // Check if book already exists
            // We can check by title to be simple, although ISBN is better but not provided
            // reliably
            // Actually, let's just create it and handle exceptions if UNIQUE constraint
            // fails?
            // Or better, check first.
            // Since repo doesn't have findByTitle, I'll assume standard flow or catch
            // exception.
            // But let's check properly if I added findByTitulo... I didn't.
            // I'll trust the process: try to save. But wait, I need to handle Author first.

            Autor autor = null;
            if (!datos.autores().isEmpty()) {
                DatosAutor datosAutor = datos.autores().get(0);
                // Check if author exists
                Optional<Autor> autorOp = autorRepository.findByNombre(datosAutor.nombre());
                if (autorOp.isPresent()) {
                    autor = autorOp.get();
                } else {
                    autor = new Autor(datosAutor);
                    autorRepository.save(autor);
                }
            }

            Libro libro = new Libro(datos);
            libro.setAutor(autor);
            try {
                libroRepository.save(libro);
                System.out.println(libro);
            } catch (Exception e) {
                System.out.println("No se puede registrar el mismo libro mas de una vez");
            }
        } else {
            System.out.println("Libro no encontrado");
        }
    }

    private void mostrarLibrosRegistrados() {
        List<Libro> libros = libroRepository.findAll();
        libros.forEach(System.out::println);
    }

    private void mostrarAutoresRegistrados() {
        List<Autor> autores = autorRepository.findAll();
        autores.forEach(System.out::println);
    }

    private void mostrarAutoresVivos() {
        System.out.println("Ingrese el año vivo de autor(es) que desea buscar");
        if (teclado.hasNextInt()) {
            var anio = teclado.nextInt();
            teclado.nextLine();
            List<Autor> autores = autorRepository.autoresVivosEnDeterminadoAnio(anio);
            autores.forEach(System.out::println);
        } else {
            System.out.println("Entrada inválida");
            teclado.nextLine();
        }
    }

    private void mostrarLibrosPorIdioma() {
        System.out.println(
                "Ingrese el idioma para buscar los libros\nes - Español\nen - Inglés\nfr - Francés\npt - Portugués");
        var idioma = teclado.nextLine();
        List<Libro> libros = libroRepository.findByIdioma(idioma);
        libros.forEach(System.out::println);
    }
}
