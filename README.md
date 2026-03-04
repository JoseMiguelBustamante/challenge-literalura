# 📚 LiterAlura - Challenge Java Alura + Oracle ONE

Aplicación de consola en **Java 17 + Spring Boot 3** que consume la API [Gutendex](https://gutendex.com/) para buscar libros del Proyecto Gutenberg y almacenarlos en una base de datos **PostgreSQL**.

---

## 🗂️ Funcionalidades (Challenge Trello)

| # | Funcionalidad |
|---|--------------|
| 1 | Buscar libro por título (consume Gutendex y guarda en BD) |
| 2 | Listar libros registrados en la BD |
| 3 | Listar autores registrados en la BD |
| 4 | Listar autores vivos en un año determinado |
| 5 | Listar libros por idioma |
| 6 | Top 10 libros más descargados |
| 7 | Buscar autor por nombre |

---

## 🛠️ Tecnologías

- **Java 17**
- **Spring Boot 3.2.3**
- **Spring Data JPA / Hibernate**
- **PostgreSQL**
- **Jackson** (deserialización JSON)
- **Maven**
- **API Gutendex**: `https://gutendex.com/books/`

---

## 📁 Estructura del proyecto

```
literalura/
├── src/main/java/com/alura/literalura/
│   ├── LiteraluraApplication.java       ← Punto de entrada
│   ├── model/
│   │   ├── Autor.java                   ← Entidad JPA Autor
│   │   ├── Libro.java                   ← Entidad JPA Libro
│   │   └── Idioma.java                  ← Enum de idiomas
│   ├── dto/
│   │   ├── DatosRespuesta.java          ← DTO raíz de Gutendex
│   │   ├── DatosLibro.java              ← DTO libro
│   │   └── DatosAutor.java              ← DTO autor
│   ├── repository/
│   │   ├── LibroRepository.java         ← JPA Repository libros
│   │   └── AutorRepository.java         ← JPA Repository autores
│   ├── service/
│   │   ├── ConsumoAPI.java              ← Cliente HTTP
│   │   ├── ConvierteDatos.java          ← Deserializador Jackson
│   │   └── LibroService.java           ← Lógica de negocio
│   └── principal/
│       └── Principal.java               ← Menú de consola
└── src/main/resources/
    └── application.properties           ← Configuración BD y API
```

---

## ⚙️ Configuración y ejecución

### 1. Requisitos previos

- Java 17+
- Maven 3.6+
- PostgreSQL corriendo localmente (puerto 5432)

### 2. Crear la base de datos

```sql
CREATE DATABASE literalura;
```

### 3. Variables de entorno (o editar `application.properties`)

```
DB_HOST=localhost
DB_NAME=literalura
DB_USER=postgres
DB_PASSWORD=tu_contraseña
```

### 4. Ejecutar el proyecto

```bash
# Clonar y entrar al directorio
cd literalura

# Compilar y ejecutar
mvn spring-boot:run
```

O con variables de entorno:

```bash
DB_PASSWORD=mi_pass mvn spring-boot:run
```

---

## 🖥️ Ejemplo de uso

```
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

Elige una opción: 1
🔍 Ingresa el título del libro a buscar: Don Quijote

✅ Libro encontrado y registrado:

╔══════════════════════════════════════╗
  LIBRO
  Título: Don Quijote
  Autor: Cervantes Saavedra, Miguel de
  Idioma: es
  Número de descargas: 19701
╚══════════════════════════════════════╝
```

---

## 📌 Notas importantes

- Al buscar un libro que ya está en la BD, **no se duplica**, se muestra el existente.
- Las relaciones Autor ↔ Libro son `@ManyToOne` / `@OneToMany`.
- Hibernate crea las tablas automáticamente con `ddl-auto=update`.
