package com.alura.literalura.model;

import jakarta.persistence.*;

@Entity
@Table(name = "libros")
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String titulo;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "autor_id")
    private Autor autor;

    private String idioma;

    private Double numeroDescargas;

    public Libro() {}

    public Libro(String titulo, Autor autor, String idioma, Double numeroDescargas) {
        this.titulo = titulo;
        this.autor = autor;
        this.idioma = idioma;
        this.numeroDescargas = numeroDescargas;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public Autor getAutor() { return autor; }
    public void setAutor(Autor autor) { this.autor = autor; }
    public String getIdioma() { return idioma; }
    public void setIdioma(String idioma) { this.idioma = idioma; }
    public Double getNumeroDescargas() { return numeroDescargas; }
    public void setNumeroDescargas(Double numeroDescargas) { this.numeroDescargas = numeroDescargas; }

    @Override
    public String toString() {
        return "\n╔══════════════════════════════════════╗" +
               "\n  LIBRO" +
               "\n  Título: " + titulo +
               "\n  Autor: " + (autor != null ? autor.getNombre() : "desconocido") +
               "\n  Idioma: " + idioma +
               "\n  Número de descargas: " + (numeroDescargas != null ? numeroDescargas.longValue() : 0) +
               "\n╚══════════════════════════════════════╝";
    }
}
