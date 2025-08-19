ForoRest

API REST de un foro para gestionar **tópicos**: creación, listado, detalle, actualización y eliminación.  
Objetivo del challenge: aplicar Spring Boot 3, JPA, validaciones, migraciones con Flyway y **autenticación JWT** para proteger los endpoints.

Alcance funcional
- **Tópicos** con: `id`, `titulo`, `mensaje`, `fechaCreacion`, `estado`, `autor`, `curso`.
- CRUD completo:
  - `GET /topicos` (con paginación/filtros opcionales)
  - `GET /topicos/{id}`
  - `POST /topicos`
  - `PUT /topicos/{id}`
  - `DELETE /topicos/{id}`
- **Autenticación**: `POST /login` → devuelve **JWT**.  
  Todas las rutas (excepto `/login`) requieren token **Bearer** válido.

Consideraciones y reglas
- **Validación** de datos de entrada (campos obligatorios).
- **No duplicados**: no se permite registrar tópicos con el mismo **título + mensaje**.
- **Manejo de errores** consistente (400/404/409, etc.).
- **Estados HTTP** correctos (201 en creación con `Location`, 204 en borrado, etc.).

Decisiones de diseño
- Separación por capas (**Controller / Service / Repository**).
- **DTOs** para entrada/salida, evitando exponer entidades directamente.
- Migraciones de base de datos con **Flyway**.
- Filtro de seguridad para validar **JWT** en cada request.

Endpoints (alto nivel)
- `POST /login` → obtiene token JWT.
- `GET /topicos` → lista (opcional: curso/año, orden por fecha).
- `GET /topicos/{id}` → detalle.
- `POST /topicos` → crear.
- `PUT /topicos/{id}` → actualizar.
- `DELETE /topicos/{id}` → eliminar.

Requisitos y ejecución rápida
- JDK 21+ (probado con Java 24), Maven, MySQL 8+.
- Crear BD (por ejemplo `foro`) y configurar credenciales en `application.properties` local.
- Definir secreto JWT (`api.security.token.secret`).
- Levantar la app: `mvn spring-boot:run`.
- Autenticarse en `POST /login`, copiar el **token** y enviarlo como **Bearer** en las demás solicitudes.
