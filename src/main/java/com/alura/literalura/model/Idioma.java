package com.alura.literalura.model;

public enum Idioma {
    es("Español"),
    en("Inglés"),
    fr("Francés"),
    pt("Portugués"),
    de("Alemán"),
    it("Italiano"),
    zh("Chino"),
    ja("Japonés"),
    ru("Ruso"),
    ar("Árabe");

    private final String nombreEnEspanol;

    Idioma(String nombreEnEspanol) {
        this.nombreEnEspanol = nombreEnEspanol;
    }

    public String getNombreEnEspanol() {
        return nombreEnEspanol;
    }

    public static Idioma fromCodigo(String codigo) {
        for (Idioma idioma : values()) {
            if (idioma.name().equalsIgnoreCase(codigo)) {
                return idioma;
            }
        }
        return null;
    }
}
