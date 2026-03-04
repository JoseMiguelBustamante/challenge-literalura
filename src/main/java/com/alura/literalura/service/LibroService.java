package com.alura.literalura.service;

import com.alura.literalura.dto.DatosAutor;
import com.alura.literalura.dto.DatosLibro;
import com.alura.literalura.dto.DatosRespuesta;
import com.alura.literalura.model.Autor;
import com.alura.literalura.model.Libro;
import com.alura.literalura.repository.AutorRepository;
import com.alura.literalura.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {

    @Value("${gutendex.api.url}")
    private String urlBase;

    @Autowired
    private ConsumoAPI consumoAPI;

    @Autowired
    private ConvierteDatos convierteDatos;

    @Autowired
    private LibroRepository libroRepository;

    @Autowired
    private AutorRepository autorRepository;

    public Libro buscarYGuardarLibro(String tituloLibro) {
        // Verificar si ya existe en la BD
        Optional<Libro> libroExistente = libroRepository.findByTituloContainingIgnoreCase(tituloLibro);
        if (libroExistente.isPresent()) {
            System.out.println("\n⚠️  El libro ya está registrado en la base de datos.");
            return libroExistente.get();
        }

        // Consultar API de Gutendex
        String url = urlBase + "?search=" + tituloLibro.replace(" ", "+");
        String json = consumoAPI.obtenerDatos(url);

        if (json == null) {
            System.out.println("\n❌ Error al conectar con la API Gutendex.");
            return null;
        }

        DatosRespuesta datosRespuesta = convierteDatos.obtenerDatos(json, DatosRespuesta.class);

        if (datosRespuesta == null || datosRespuesta.libros().isEmpty()) {
            System.out.println("\n❌ Libro no encontrado en Gutendex.");
            return null;
        }

        DatosLibro datosLibro = datosRespuesta.libros().get(0);

        // Obtener o crear autor
        Autor autor = null;
        if (!datosLibro.autores().isEmpty()) {
            DatosAutor datosAutor = datosLibro.autores().get(0);
            Optional<Autor> autorExistente = autorRepository.findByNombre(datosAutor.nombre());
            if (autorExistente.isPresent()) {
                autor = autorExistente.get();
            } else {
                autor = new Autor(datosAutor.nombre(), datosAutor.anioNacimiento(), datosAutor.anioFallecimiento());
                autor = autorRepository.save(autor);
            }
        }

        // Crear y guardar libro
        String idioma = datosLibro.idiomas().isEmpty() ? "desconocido" : datosLibro.idiomas().get(0);
        Libro libro = new Libro(datosLibro.titulo(), autor, idioma, datosLibro.numeroDescargas());

        return libroRepository.save(libro);
    }

    public List<Libro> listarLibrosRegistrados() {
        return libroRepository.findAll();
    }

    public List<Libro> listarLibrosPorIdioma(String idioma) {
        return libroRepository.findByIdiomaIgnoreCase(idioma);
    }

    public List<Libro> obtenerTop10Libros() {
        return libroRepository.findTop10ByOrderByNumeroDescargasDesc();
    }

    public List<Autor> listarAutoresRegistrados() {
        return autorRepository.findAll();
    }

    public List<Autor> listarAutoresVivosEnAnio(Integer anio) {
        return autorRepository.findAutoresVivosEnAnio(anio);
    }

    public List<Autor> buscarAutorPorNombre(String nombre) {
        return autorRepository.findByNombreContaining(nombre);
    }
}
