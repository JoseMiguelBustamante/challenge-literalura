package com.alura.literalura.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

// DTO raíz de la respuesta de Gutendex
@JsonIgnoreProperties(ignoreUnknown = true)
public record DatosRespuesta(
    @JsonAlias("count") int total,
    @JsonAlias("results") List<DatosLibro> libros
) {}
