package com.alura.literalura.principal;

import com.alura.literalura.model.Autor;
import com.alura.literalura.model.Idioma;
import com.alura.literalura.model.Libro;
import com.alura.literalura.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class Principal {

    @Autowired
    private LibroService libroService;

    private final Scanner scanner = new Scanner(System.in);

    public void muestraElMenu() {
        int opcion = -1;

        while (opcion != 0) {
            imprimirMenu();
            try {
                opcion = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("\n⚠️  Por favor ingresa un número válido.");
                continue;
            }

            switch (opcion) {
                case 1 -> buscarLibroPorTitulo();
                case 2 -> listarLibrosRegistrados();
                case 3 -> listarAutoresRegistrados();
                case 4 -> listarAutoresVivosEnAnio();
                case 5 -> listarLibrosPorIdioma();
                case 6 -> mostrarTop10Libros();
                case 7 -> buscarAutorPorNombre();
                case 0 -> System.out.println("\n👋 ¡Hasta luego! Gracias por usar LiterAlura.");
                default -> System.out.println("\n⚠️  Opción no válida. Por favor elige entre 0 y 7.");
            }
        }
    }

    private void imprimirMenu() {
        System.out.println("""
                
                ╔══════════════════════════════════════════╗
                ║          📚  LITERALURA  📚              ║
                ╠══════════════════════════════════════════╣
                ║  1 - Buscar libro por título             ║
                ║  2 - Listar libros registrados           ║
                ║  3 - Listar autores registrados          ║
                ║  4 - Listar autores vivos en un año      ║
                ║  5 - Listar libros por idioma            ║
                ║  6 - Top 10 libros más descargados       ║
                ║  7 - Buscar autor por nombre             ║
                ║  0 - Salir                               ║
                ╚══════════════════════════════════════════╝
                """);
        System.out.print("Elige una opción: ");
    }

    // ─── OPCIÓN 1 ───────────────────────────────────────────────────────────────
    private void buscarLibroPorTitulo() {
        System.out.print("\n🔍 Ingresa el título del libro a buscar: ");
        String titulo = scanner.nextLine().trim();

        if (titulo.isBlank()) {
            System.out.println("⚠️  Debes ingresar un título.");
            return;
        }

        Libro libro = libroService.buscarYGuardarLibro(titulo);
        if (libro != null) {
            System.out.println("\n✅ Libro encontrado y registrado:");
            System.out.println(libro);
        }
    }

    // ─── OPCIÓN 2 ───────────────────────────────────────────────────────────────
    private void listarLibrosRegistrados() {
        List<Libro> libros = libroService.listarLibrosRegistrados();
        if (libros.isEmpty()) {
            System.out.println("\n📭 No hay libros registrados aún. Busca algún libro primero.");
            return;
        }
        System.out.println("\n📚 Libros registrados (" + libros.size() + "):");
        libros.forEach(System.out::println);
    }

    // ─── OPCIÓN 3 ───────────────────────────────────────────────────────────────
    private void listarAutoresRegistrados() {
        List<Autor> autores = libroService.listarAutoresRegistrados();
        if (autores.isEmpty()) {
            System.out.println("\n📭 No hay autores registrados aún.");
            return;
        }
        System.out.println("\n✍️  Autores registrados (" + autores.size() + "):");
        autores.forEach(System.out::println);
    }

    // ─── OPCIÓN 4 ───────────────────────────────────────────────────────────────
    private void listarAutoresVivosEnAnio() {
        System.out.print("\n📅 Ingresa el año para buscar autores vivos: ");
        try {
            int anio = Integer.parseInt(scanner.nextLine().trim());
            List<Autor> autores = libroService.listarAutoresVivosEnAnio(anio);
            if (autores.isEmpty()) {
                System.out.println("\n📭 No se encontraron autores vivos en el año " + anio + ".");
            } else {
                System.out.println("\n✍️  Autores vivos en " + anio + " (" + autores.size() + "):");
                autores.forEach(System.out::println);
            }
        } catch (NumberFormatException e) {
            System.out.println("⚠️  Por favor ingresa un año válido.");
        }
    }

    // ─── OPCIÓN 5 ───────────────────────────────────────────────────────────────
    private void listarLibrosPorIdioma() {
        System.out.println("""
                
                🌍 Idiomas disponibles:
                  es - Español
                  en - Inglés
                  fr - Francés
                  pt - Portugués
                  de - Alemán
                  it - Italiano
                  zh - Chino
                  ja - Japonés
                  ru - Ruso
                  ar - Árabe
                """);
        System.out.print("Ingresa el código del idioma: ");
        String codigoIdioma = scanner.nextLine().trim().toLowerCase();

        Idioma idioma = Idioma.fromCodigo(codigoIdioma);
        if (idioma == null) {
            System.out.println("⚠️  Código de idioma no reconocido.");
            return;
        }

        List<Libro> libros = libroService.listarLibrosPorIdioma(codigoIdioma);
        if (libros.isEmpty()) {
            System.out.println("\n📭 No hay libros en " + idioma.getNombreEnEspanol() + " registrados.");
        } else {
            System.out.println("\n📚 Libros en " + idioma.getNombreEnEspanol() + " (" + libros.size() + "):");
            libros.forEach(System.out::println);
        }
    }

    // ─── OPCIÓN 6 ───────────────────────────────────────────────────────────────
    private void mostrarTop10Libros() {
        List<Libro> top10 = libroService.obtenerTop10Libros();
        if (top10.isEmpty()) {
            System.out.println("\n📭 No hay libros registrados para mostrar el top 10.");
            return;
        }
        System.out.println("\n🏆 Top 10 libros más descargados:");
        for (int i = 0; i < top10.size(); i++) {
            Libro l = top10.get(i);
            System.out.printf("  %d. %s — %.0f descargas%n",
                    i + 1, l.getTitulo(), l.getNumeroDescargas() != null ? l.getNumeroDescargas() : 0);
        }
    }

    // ─── OPCIÓN 7 ───────────────────────────────────────────────────────────────
    private void buscarAutorPorNombre() {
        System.out.print("\n🔍 Ingresa el nombre del autor a buscar: ");
        String nombre = scanner.nextLine().trim();

        if (nombre.isBlank()) {
            System.out.println("⚠️  Debes ingresar un nombre.");
            return;
        }

        List<Autor> autores = libroService.buscarAutorPorNombre(nombre);
        if (autores.isEmpty()) {
            System.out.println("\n📭 No se encontró ningún autor con ese nombre en la base de datos.");
        } else {
            System.out.println("\n✍️  Autores encontrados (" + autores.size() + "):");
            autores.forEach(System.out::println);
        }
    }
}
