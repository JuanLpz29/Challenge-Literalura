# 📚 Literalura - Desafío Alura Latam

Proyecto desarrollado como parte del desafío técnico de Alura Latam, enfocado en el consumo de la API [Gutendex](https://gutendex.com/) para explorar libros del Proyecto Gutenberg. La aplicación permite buscar libros por título, persistirlos en una base de datos PostgreSQL y visualizar autores, idiomas y estadísticas relevantes.

---

## 🚀 Tecnologías utilizadas

- **Java 17**
- **Spring Boot 3**
- **Spring Data JPA**
- **PostgreSQL**
- **HttpClient (Java Nativo)**
- **Jackson (ObjectMapper)**
- **Maven**

---

## 🧠 Funcionalidades principales

- 🔍 **Búsqueda de libros** por título usando la API Gutendex.
- 📥 **Deserialización robusta** con DTOs para evitar errores de mapeo.
- 🧱 **Persistencia en PostgreSQL** con entidades `Libro` y `Autor`.
- 🧹 **Modularidad y limpieza**: separación de responsabilidades en servicios, clientes y mappers.
- 📄 **Documentación clara** y estructura profesional del repositorio.

---

# 🗂️ Estructura del proyecto

```
src/
├── dto/                  # DTOs para deserialización de la API
├── models/               # Entidades JPA: Libro, Autor
├── services/             # Cliente Gutendex y lógica de negocio
├── repositories/         # Interfaces JPA para persistencia
├── tools/                # Constantes y utilidades
└── LiteraluraApplication.java
```

# 🧪 Ejecución local

# 1. Clona el repositorio
git clone https://github.com/tu-usuario/Literalura.git
cd Literalura

# 2. Configura tu base de datos PostgreSQL en application.properties
### (Edita el archivo src/main/resources/application.properties con tus credenciales)
echo "
spring.datasource.url=jdbc:postgresql://localhost:5432/literalura
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
" > src/main/resources/application.properties

# 3. Ejecuta la aplicación
mvn spring-boot:run

# 📌 Notas técnicas

### - Se utiliza LibroDTO y AutorDTO para evitar acoplamiento directo con entidades JPA.
### - El LibroMapper convierte los DTO en entidades listas para persistir.
### - Se fuerza libro.setId(null) para evitar conflictos al guardar libros nuevos.
### - Se verifica si el autor ya existe antes de persistir, evitando duplicados.
