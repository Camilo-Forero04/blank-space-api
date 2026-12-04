# Blank Space API

> Backend REST para la plataforma e-commerce **Blank Space**, dedicada a la venta de prendas personalizables con gestión de catálogo, variantes (talla, color e imagen), diseños adicionales, usuarios y pedidos.

<p align="center">
  <img src="https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 17" />
  <img src="https://img.shields.io/badge/Spring_Boot-4.2.0-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" alt="Spring Boot 4.2.0" />
  <img src="https://img.shields.io/badge/Spring_Security-Enabled-6DB33F?style=for-the-badge&logo=springsecurity&logoColor=white" alt="Spring Security" />
  <img src="https://img.shields.io/badge/PostgreSQL-Database-4169E1?style=for-the-badge&logo=postgresql&logoColor=white" alt="PostgreSQL" />
  <img src="https://img.shields.io/badge/Springdoc_OpenAPI-3.0.3-85EA2D?style=for-the-badge&logo=swagger&logoColor=black" alt="Springdoc OpenAPI 3.0.3" />
  <img src="https://img.shields.io/badge/Maven-3.10.2-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" alt="Maven 3.10.2" />
</p>

---

## Tabla de Contenidos

- [Stack Tecnológico](#stack-tecnológico)
- [Arquitectura del Proyecto](#arquitectura-del-proyecto)
- [Modelo de Datos (MER)](#modelo-de-datos-mer)
- [Instalación y Ejecución Local](#instalación-y-ejecución-local)
- [Endpoints Disponibles](#endpoints-disponibles)
- [Convenciones de Código](#convenciones-de-código)

---

## Stack Tecnológico

| Categoría | Tecnología / Dependencia | Versión / Alcance |
| :--- | :--- | :--- |
| **Lenguaje** | Java | `17` |
| **Framework** | Spring Boot (`spring-boot-starter-parent`) | `4.2.0` |
| **Web REST** | `spring-boot-starter-webmvc` | Gestionada por Spring Boot |
| **Persistencia / ORM** | `spring-boot-starter-data-jpa` (Hibernate / Jakarta JPA) | Gestionada por Spring Boot |
| **Validación** | `spring-boot-starter-validation` (Jakarta Bean Validation) | Gestionada por Spring Boot |
| **Seguridad** | `spring-boot-starter-security` (BCrypt + `SecurityFilterChain`) | Gestionada por Spring Boot |
| **Base de Datos** | PostgreSQL (`org.postgresql:postgresql`) | `runtime` |
| **Documentación API** | Springdoc OpenAPI / Swagger UI (`org.springdoc:springdoc-openapi-starter-webmvc-ui`) | `3.0.3` |
| **Testing** | `spring-boot-starter-webmvc-test`, `spring-boot-starter-data-jpa-test`, `spring-boot-starter-validation-test` | `test` |
| **Gestión de Build** | Maven Wrapper (`./mvnw`) | Maven `3.10.2` (Wrapper `3.3.4`) |

---

## Arquitectura del Proyecto

El proyecto sigue una arquitectura en capas clásica de Spring Boot bajo el paquete base `com.blank_space_api`:

```text
blank-space-api/
├── pom.xml
├── mvnw / mvnw.cmd
└── src/
    ├── main/
    │   ├── java/com/blank_space_api/
    │   │   ├── BlankSpaceApiApplication.java   # Punto de entrada de la aplicación Spring Boot
    │   │   ├── config/                         # Configuración de seguridad y carga inicial de datos
    │   │   │   ├── Data.java                   # CommandLineRunner que inicializa los roles ADMIN y CLIENTE
    │   │   │   └── SecurityConfig.java         # BCryptPasswordEncoder y SecurityFilterChain
    │   │   ├── controller/                     # Controladores REST (endpoints HTTP y validación @Valid)
    │   │   │   ├── CategoriaDisenioController.java
    │   │   │   ├── CategoriaPrendaController.java
    │   │   │   ├── ColorController.java
    │   │   │   ├── DetalleEnvioController.java
    │   │   │   ├── DetallePedidoController.java
    │   │   │   ├── DisenioController.java
    │   │   │   ├── ImagenProductoController.java
    │   │   │   ├── PedidoController.java
    │   │   │   ├── ProductoController.java
    │   │   │   ├── ProductoVarianteController.java
    │   │   │   ├── TallaController.java
    │   │   │   └── UsuarioController.java
    │   │   ├── dto/                            # DTOs para contratos JSON (Request, Response, Error)
    │   │   │   ├── CambiarEstadoRequest.java
    │   │   │   ├── CategoriaDisenioRequest.java
    │   │   │   ├── CategoriaDisenioResponse.java
    │   │   │   ├── CategoriaPrendaRequest.java
    │   │   │   ├── CategoriaPrendaResponse.java
    │   │   │   ├── ColorRequest.java
    │   │   │   ├── ColorResponse.java
    │   │   │   ├── DetalleEnvioRequest.java
    │   │   │   ├── DetalleEnvioResponse.java
    │   │   │   ├── DetallePedidoRequest.java
    │   │   │   ├── DetallePedidoResponse.java
    │   │   │   ├── DisenioRequest.java
    │   │   │   ├── DisenioResponse.java
    │   │   │   ├── ErrorResponse.java
    │   │   │   ├── ImagenProductoRequest.java
    │   │   │   ├── ImagenProductoResponse.java
    │   │   │   ├── LoginRequest.java
    │   │   │   ├── PedidoRequest.java
    │   │   │   ├── PedidoResponse.java
    │   │   │   ├── ProductoRequest.java
    │   │   │   ├── ProductoResponse.java
    │   │   │   ├── ProductoVarianteRequest.java
    │   │   │   ├── ProductoVarianteResponse.java
    │   │   │   ├── RegistroRequest.java
    │   │   │   ├── TallaRequest.java
    │   │   │   ├── TallaResponse.java
    │   │   │   └── UsuarioResponse.java
    │   │   ├── exceptions/                     # Excepciones de dominio y manejo centralizado (@RestControllerAdvice)
    │   │   │   ├── ManejadorDeErrores.java
    │   │   │   ├── NoAutorizadaException.java
    │   │   │   ├── RecursoDuplicadoException.java
    │   │   │   ├── RecursoNoEncontradoException.java
    │   │   │   └── ReglaDeNegocioException.java
    │   │   ├── model/                          # Entidades JPA y enums mapeados a tablas de PostgreSQL
    │   │   │   ├── CategoriaDisenio.java
    │   │   │   ├── CategoriaPrenda.java
    │   │   │   ├── Color.java
    │   │   │   ├── DetalleEnvio.java
    │   │   │   ├── DetallePedido.java
    │   │   │   ├── Disenio.java
    │   │   │   ├── EstadoPedido.java
    │   │   │   ├── ImagenProducto.java
    │   │   │   ├── Pedido.java
    │   │   │   ├── Producto.java
    │   │   │   ├── ProductoVariante.java
    │   │   │   ├── Rol.java
    │   │   │   ├── Talla.java
    │   │   │   └── Usuario.java
    │   │   ├── repository/                     # Interfaces Spring Data JPA para acceso a datos
    │   │   │   ├── CategoriaDisenioRepository.java
    │   │   │   ├── CategoriaPrendaRepository.java
    │   │   │   ├── ColorRepository.java
    │   │   │   ├── DetalleEnvioRepository.java
    │   │   │   ├── DetallePedidoRepository.java
    │   │   │   ├── DisenioRepository.java
    │   │   │   ├── ImagenProductoRepository.java
    │   │   │   ├── PedidoRepository.java
    │   │   │   ├── ProductoRepository.java
    │   │   │   ├── ProductoVarianteRepository.java
    │   │   │   ├── RolRepository.java
    │   │   │   ├── TallaRepository.java
    │   │   │   └── UsuarioRepository.java
    │   │   └── service/                        # Lógica de negocio, reglas de unicidad y mapeo DTO ↔ Entidad
    │   │       ├── CategoriaDisenioService.java
    │   │       ├── CategoriaPrendaService.java
    │   │       ├── ColorService.java
    │   │       ├── DetalleEnvioService.java
    │   │       ├── DetallePedidoService.java
    │   │       ├── DisenioService.java
    │   │       ├── ImagenProductoService.java
    │   │       ├── PedidoService.java
    │   │       ├── ProductoService.java
    │   │       ├── ProductoVarianteService.java
    │   │       ├── TallaService.java
    │   │       └── UsuarioService.java
    │   └── resources/
    │       └── application.properties          # Configuración de Spring, JPA y variables de entorno
    └── test/
        └── java/com/blank_space_api/
            └── BlankSpaceApiApplicationTests.java
```

---

## Modelo de Datos (MER)

El siguiente diagrama refleja el modelo entidad-relación completo del dominio de **Blank Space API**:

```mermaid
erDiagram
    Rol {
        bigint id_rol PK
        varchar nombre
    }

    Usuario {
        bigint id_usuario PK
        varchar nombre_completo
        varchar correo
        varchar contrasena
        bigint id_rol FK
    }

    Categoria_prenda {
        bigint id_categoria_prenda PK
        varchar nombre
    }

    Producto {
        bigint id_producto PK
        varchar nombre
        decimal precio
        bigint id_categoria FK
    }

    Color {
        bigint id_color PK
        varchar nombre
    }

    Talla {
        bigint id_talla PK
        varchar nombre
    }

    imagen_producto {
        bigint id_imagen_producto PK
        varchar imagen
    }

    Producto_variante {
        bigint id_producto_variante PK
        bigint id_talla FK
        bigint id_producto FK
        bigint id_color FK
        int stock
        bigint id_imagen_producto FK
    }

    Categoria_disenio {
        bigint id_categoria_disenio PK
        varchar nombre
    }

    Disenio {
        bigint id_disenio PK
        varchar imagen
        decimal precio_adicional
        bigint id_categoria_disenio FK
    }

    detalle_envio {
        bigint id_detalle_envio PK
        varchar ciudad
        varchar telefono
        varchar barrio
        varchar direccion
    }

    Pedido {
        bigint id_pedido PK
        timestamp fecha_creacion
        varchar estado
        decimal total
        bigint id_usuario FK
        bigint id_detalle_envio FK
    }

    detalle_pedido {
        bigint id_detalle_pedido PK
        int cantidad
        bigint id_disenio FK
        bigint id_producto_variante FK
        decimal precio_unitario
        bigint id_pedido FK
    }

    Rol ||--o{ Usuario : "tiene"
    Usuario ||--o{ Pedido : "realiza"
    Categoria_prenda ||--o{ Producto : "clasifica"
    Producto ||--o{ Producto_variante : "tiene"
    Color ||--o{ Producto_variante : "aplica"
    Talla ||--o{ Producto_variante : "aplica"
    imagen_producto ||--o{ Producto_variante : "ilustra"
    Producto_variante ||--o{ detalle_pedido : "incluye"
    Categoria_disenio ||--o{ Disenio : "agrupa"
    Disenio |o--o{ detalle_pedido : "personaliza"
    detalle_envio ||--|| Pedido : "corresponde"
    Pedido ||--o{ detalle_pedido : "contiene"
```

### Estado de Implementación por Entidad

| Tabla / Entidad | Estado actual | Notas |
| :--- | :--- | :--- |
| `Rol` | Implementada | Entidad JPA (`rol`), `RolRepository` y precarga automática de roles `ADMIN` y `CLIENTE` mediante `Data`. |
| `Usuario` | Implementada | Entidad JPA (`usuario`), repositorio, servicio con cifrado BCrypt, DTOs y controlador (`/api/usuarios`). |
| `Color` | Implementada | Entidad JPA, repositorio, servicio, DTOs y controlador CRUD completo (`/api/colores`). |
| `Talla` | Implementada | Entidad JPA, repositorio, servicio, DTOs y controlador CRUD completo (`/api/tallas`). |
| `imagen_producto` | Implementada | Entidad JPA (`imagen_producto`), repositorio, servicio, DTOs y controlador CRUD completo (`/api/imagenes-producto`). |
| `Categoria_disenio` | Implementada | Entidad JPA (`categorias_disenio`), repositorio, servicio, DTOs y controlador CRUD completo (`/api/categorias-diseño`). |
| `Disenio` | Implementada parcialmente | Entidad JPA, repositorio, servicio, DTOs y controlador con `GET`, `GET /{id}` y `POST` (`/api/diseños`). |
| `detalle_envio` | Implementada | Entidad JPA, repositorio, servicio, DTOs y controlador CRUD completo (`/api/detalleenvio`). |
| `Categoria_prenda` | Implementada | Entidad JPA (`categoria_prenda`), repositorio, servicio, DTOs y controlador CRUD completo (`/api/categorias-prenda`). |
| `Producto` | Implementada | Entidad JPA (`producto`), repositorio, servicio, DTOs y controlador CRUD completo con filtro por categoría (`/api/productos`). |
| `Producto_variante` | Implementada | Entidad JPA (`producto_variante`) con restricción única `(id_producto, id_color, id_talla)`, repositorio, servicio, DTOs y controlador CRUD completo (`/api/productos-variantes`). |
| `Pedido` | Implementada parcialmente | Entidad JPA (`pedido`), enum `EstadoPedido`, repositorio, servicio, DTOs y controlador con `GET /{id}`, `GET /usuario/{idUsuario}` y `PUT /{id}/estado` (`/api/pedidos`). |
| `detalle_pedido` | Implementada parcialmente | Entidad JPA (`DetallePedido`), repositorio, servicio, DTOs y controlador con `GET`, `GET /{id}` y `POST` (`/api/detalle_pedidos`). |

---

## Instalación y Ejecución Local

### Prerrequisitos

- **Java 17** (JDK 17 o superior compatible)
- **PostgreSQL** en ejecución (local o remoto)
- **Git**

### 1. Clonar el repositorio

```bash
git clone https://github.com/Camilo-Forero04/blank-space-api.git
cd blank-space-api
```

### 2. Crear la base de datos en PostgreSQL

Crea una base de datos vacía en tu instancia de PostgreSQL, por ejemplo:

```sql
CREATE DATABASE blank_space_db;
```

### 3. Configurar las variables de entorno

El archivo `src/main/resources/application.properties` carga de forma opcional un archivo `.env` en la raíz del proyecto (`spring.config.import=optional:file:.env[.properties]`), permitiendo también inyectar variables directamente desde el entorno (Docker, Render, Railway, etc.).

Crea un archivo `.env` en la raíz del proyecto (este archivo está ignorado por `.gitignore` para evitar exponer credenciales):

```properties
DB_URL=jdbc:postgresql://localhost:5432/blank_space_db
DB_USERNAME=tu_usuario_postgres
DB_PASSWORD=tu_contrasena_postgres
```

> **Nota:** Hibernate está configurado con `spring.jpa.hibernate.ddl-auto=update`, por lo que creará y actualizará automáticamente las tablas de las entidades implementadas al iniciar el servidor. Además, `Data` (`CommandLineRunner`) inserta automáticamente los roles `ADMIN` y `CLIENTE` si aún no existen en la base de datos.

### 4. Levantar el servidor

En **Linux / macOS**:

```bash
./mvnw spring-boot:run
```

En **Windows (PowerShell / CMD)**:

```powershell
.\mvnw.cmd spring-boot:run
```

La API quedará disponible por defecto en `http://localhost:8080`.

- **Swagger UI:** `http://localhost:8080/swagger-ui/index.html`
- **Especificación OpenAPI (JSON):** `http://localhost:8080/v3/api-docs`

---

## Endpoints Disponibles

A continuación se documentan los endpoints expuestos por los 12 controladores implementados en el repositorio (`UsuarioController`, `CategoriaPrendaController`, `ProductoController`, `ColorController`, `TallaController`, `ImagenProductoController`, `ProductoVarianteController`, `CategoriaDisenioController`, `DisenioController`, `DetalleEnvioController`, `PedidoController` y `DetallePedidoController`).

### Usuarios — `/api/usuarios`

| Método | Ruta | Descripción | Respuesta esperada |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/usuarios/registro` | Registra un nuevo usuario con rol `CLIENTE` y contraseña cifrada con BCrypt (valida unicidad de correo). | `201 Created` / `400 Bad Request` / `409 Conflict` |
| `POST` | `/api/usuarios/login` | Valida correo y contraseña de un usuario registrado. | `200 OK` / `400 Bad Request` / `401 Unauthorized` |
| `GET` | `/api/usuarios` | Lista todos los usuarios registrados. | `200 OK` (`List<UsuarioResponse>`) |
| `GET` | `/api/usuarios/{id}` | Obtiene un usuario por su ID. | `200 OK` / `404 Not Found` |
| `DELETE` | `/api/usuarios/{id}` | Elimina un usuario por su ID. | `204 No Content` / `404 Not Found` |

**Ejemplo de payload (`POST /api/usuarios/registro` — `RegistroRequest`):**

```json
{
  "nombreCompleto": "Laura Gómez",
  "correo": "laura@example.com",
  "contrasena": "Password123"
}
```

**Ejemplo de payload (`POST /api/usuarios/login` — `LoginRequest`):**

```json
{
  "correo": "laura@example.com",
  "contrasena": "Password123"
}
```

**Ejemplo de respuesta (`UsuarioResponse`):**

```json
{
  "id": 1,
  "nombreCompleto": "Laura Gómez",
  "correo": "laura@example.com",
  "rol": "CLIENTE"
}
```

---

### Categorías de Prenda — `/api/categorias-prenda`

| Método | Ruta | Descripción | Respuesta esperada |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/categorias-prenda` | Lista todas las categorías de prenda registradas. | `200 OK` (`List<CategoriaPrendaResponse>`) |
| `GET` | `/api/categorias-prenda/{id}` | Obtiene una categoría de prenda por su ID. | `200 OK` / `404 Not Found` |
| `POST` | `/api/categorias-prenda` | Crea una nueva categoría de prenda (valida unicidad sin distinguir mayúsculas). | `201 Created` / `400 Bad Request` |
| `PUT` | `/api/categorias-prenda/{id}` | Actualiza el nombre de una categoría de prenda existente. | `200 OK` / `400 Bad Request` / `404 Not Found` |
| `DELETE` | `/api/categorias-prenda/{id}` | Elimina una categoría de prenda por su ID. | `204 No Content` / `404 Not Found` |

**Ejemplo de payload (`POST` / `PUT` — `CategoriaPrendaRequest`):**

```json
{
  "nombre": "Camisetas"
}
```

**Ejemplo de respuesta (`CategoriaPrendaResponse`):**

```json
{
  "idCategoriaPrenda": 1,
  "nombre": "Camisetas"
}
```

---

### Productos — `/api/productos`

| Método | Ruta | Descripción | Respuesta esperada |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/productos` | Lista todos los productos registrados. | `200 OK` (`List<ProductoResponse>`) |
| `GET` | `/api/productos/{id}` | Obtiene un producto por su ID. | `200 OK` / `404 Not Found` |
| `GET` | `/api/productos/categoria/{idCategoria}` | Lista los productos pertenecientes a una categoría de prenda. | `200 OK` (`List<ProductoResponse>`) |
| `POST` | `/api/productos` | Crea un nuevo producto asociado a una categoría existente. | `201 Created` / `400 Bad Request` / `404 Not Found` |
| `PUT` | `/api/productos/{id}` | Actualiza los datos de un producto existente. | `200 OK` / `400 Bad Request` / `404 Not Found` |
| `DELETE` | `/api/productos/{id}` | Elimina un producto por su ID. | `204 No Content` / `404 Not Found` |

**Ejemplo de payload (`POST` / `PUT` — `ProductoRequest`):**

```json
{
  "nombre": "Camiseta Oversize",
  "precio": 65000.00,
  "idCategoria": 1
}
```

**Ejemplo de respuesta (`ProductoResponse`):**

```json
{
  "idProducto": 1,
  "nombre": "Camiseta Oversize",
  "precio": 65000.00,
  "idCategoria": 1
}
```

---

### Colores — `/api/colores`

| Método | Ruta | Descripción | Respuesta esperada |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/colores` | Lista todos los colores registrados. | `200 OK` (`List<ColorResponse>`) |
| `GET` | `/api/colores/{id}` | Obtiene un color por su ID. | `200 OK` / `404 Not Found` |
| `POST` | `/api/colores` | Crea un nuevo color (valida unicidad sin distinguir mayúsculas). | `201 Created` / `409 Conflict` |
| `PUT` | `/api/colores/{id}` | Actualiza el nombre de un color existente. | `200 OK` / `404 Not Found` / `409 Conflict` |
| `DELETE` | `/api/colores/{id}` | Elimina un color por su ID. | `204 No Content` / `404 Not Found` |

**Ejemplo de payload (`POST` / `PUT` — `ColorRequest`):**

```json
{
  "nombre": "Negro"
}
```

**Ejemplo de respuesta (`ColorResponse`):**

```json
{
  "id": 1,
  "nombre": "Negro"
}
```

---

### Tallas — `/api/tallas`

| Método | Ruta | Descripción | Respuesta esperada |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/tallas` | Lista todas las tallas registradas. | `200 OK` (`List<TallaResponse>`) |
| `GET` | `/api/tallas/{id}` | Obtiene una talla por su ID. | `200 OK` / `404 Not Found` |
| `POST` | `/api/tallas` | Crea una nueva talla (valida unicidad sin distinguir mayúsculas). | `201 Created` / `409 Conflict` |
| `PUT` | `/api/tallas/{id}` | Actualiza el nombre de una talla existente. | `200 OK` / `404 Not Found` / `409 Conflict` |
| `DELETE` | `/api/tallas/{id}` | Elimina una talla por su ID. | `204 No Content` / `404 Not Found` |

**Ejemplo de payload (`POST` / `PUT` — `TallaRequest`):**

```json
{
  "nombre": "M"
}
```

**Ejemplo de respuesta (`TallaResponse`):**

```json
{
  "id": 1,
  "nombre": "M"
}
```

---

### Imágenes de Producto — `/api/imagenes-producto`

| Método | Ruta | Descripción | Respuesta esperada |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/imagenes-producto` | Lista todas las imágenes de producto registradas. | `200 OK` (`List<ImagenProductoResponse>`) |
| `GET` | `/api/imagenes-producto/{id}` | Obtiene una imagen de producto por su ID. | `200 OK` / `404 Not Found` |
| `POST` | `/api/imagenes-producto` | Registra una nueva URL o ruta de imagen (máx. 500 caracteres). | `201 Created` / `400 Bad Request` |
| `PUT` | `/api/imagenes-producto/{id}` | Actualiza la URL o ruta de una imagen existente. | `200 OK` / `400 Bad Request` / `404 Not Found` |
| `DELETE` | `/api/imagenes-producto/{id}` | Elimina una imagen de producto por su ID. | `204 No Content` / `404 Not Found` |

**Ejemplo de payload (`POST` / `PUT` — `ImagenProductoRequest`):**

```json
{
  "imagenUrl": "https://cdn.blankspace.com/prendas/camiseta-negra.jpg"
}
```

**Ejemplo de respuesta (`ImagenProductoResponse`):**

```json
{
  "id": 1,
  "imagenUrl": "https://cdn.blankspace.com/prendas/camiseta-negra.jpg"
}
```

---

### Variantes de Producto — `/api/productos-variantes`

| Método | Ruta | Descripción | Respuesta esperada |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/productos-variantes` | Lista todas las variantes de producto registradas. | `200 OK` (`List<ProductoVarianteResponse>`) |
| `GET` | `/api/productos-variantes/producto/{productoId}` | Lista las variantes asociadas a un producto específico. | `200 OK` / `404 Not Found` |
| `GET` | `/api/productos-variantes/{id}` | Obtiene una variante de producto por su ID. | `200 OK` / `404 Not Found` |
| `POST` | `/api/productos-variantes` | Crea una nueva variante (valida unicidad de la combinación producto, color y talla). | `201 Created` / `400 Bad Request` / `404 Not Found` / `409 Conflict` |
| `PUT` | `/api/productos-variantes/{id}` | Actualiza el stock o las relaciones de una variante existente. | `200 OK` / `400 Bad Request` / `404 Not Found` / `409 Conflict` |
| `DELETE` | `/api/productos-variantes/{id}` | Elimina una variante de producto por su ID. | `204 No Content` / `404 Not Found` |

**Ejemplo de payload (`POST` / `PUT` — `ProductoVarianteRequest`):**

```json
{
  "stock": 25,
  "productoId": 1,
  "colorId": 1,
  "tallaId": 1,
  "imagenProductoId": 1
}
```

**Ejemplo de respuesta (`ProductoVarianteResponse`):**

```json
{
  "id": 1,
  "stock": 25,
  "productoId": 1,
  "productoNombre": "Camiseta Oversize",
  "colorId": 1,
  "colorNombre": "Negro",
  "tallaId": 1,
  "tallaNombre": "M",
  "imagenProductoId": 1,
  "imagenUrl": "https://cdn.blankspace.com/prendas/camiseta-negra.jpg"
}
```

---

### Categorías de Diseño — `/api/categorias-diseño`

| Método | Ruta | Descripción | Respuesta esperada |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/categorias-diseño` | Lista todas las categorías de diseño y los IDs de sus diseños asociados. | `200 OK` (`List<CategoriaDisenioResponse>`) |
| `GET` | `/api/categorias-diseño/{id}` | Obtiene una categoría de diseño por su ID. | `200 OK` / `404 Not Found` |
| `POST` | `/api/categorias-diseño` | Crea una nueva categoría de diseño. | `201 Created` / `400 Bad Request` |
| `PUT` | `/api/categorias-diseño/{id}` | Actualiza el nombre de una categoría de diseño existente. | `200 OK` / `400 Bad Request` / `404 Not Found` |
| `DELETE` | `/api/categorias-diseño/{id}` | Elimina una categoría de diseño por su ID. | `204 No Content` / `404 Not Found` |

**Ejemplo de payload (`POST` / `PUT` — `CategoriaDisenioRequest`):**

```json
{
  "nombre": "Estampado"
}
```

**Ejemplo de respuesta (`CategoriaDisenioResponse`):**

```json
{
  "id": 1,
  "nombre": "Estampado",
  "disenios": [1, 2]
}
```

---

### Diseños — `/api/diseños`

| Método | Ruta | Descripción | Respuesta esperada |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/diseños` | Lista todos los diseños registrados. | `200 OK` (`List<DisenioResponse>`) |
| `GET` | `/api/diseños/{id}` | Obtiene un diseño por su ID. | `200 OK` / `404 Not Found` |
| `POST` | `/api/diseños` | Crea un nuevo diseño asociado a una categoría existente. | `201 Created` / `400 Bad Request` / `409 Conflict` |

> **Nota:** Si la categoría asociada se llama `"Estampado"`, la entidad `Disenio` asigna automáticamente `precio_adicional = 10000`; si se llama `"Bordado"`, asigna `25000`.

**Ejemplo de payload (`POST` — `DisenioRequest`):**

```json
{
  "imagen": "https://cdn.blankspace.com/disenios/estrella.png",
  "precio_adicional": 10000,
  "categoriaDisenioId": 1
}
```

**Ejemplo de respuesta (`DisenioResponse`):**

```json
{
  "id": 1,
  "imagen": "https://cdn.blankspace.com/disenios/estrella.png",
  "precio_adicional": 10000,
  "categoriaDisenio": "Estampado"
}
```

---

### Detalles de Envío — `/api/detalleenvio`

| Método | Ruta | Descripción | Respuesta esperada |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/detalleenvio` | Lista todos los detalles de envío registrados. | `200 OK` (`List<DetalleEnvioResponse>`) |
| `GET` | `/api/detalleenvio/{id}` | Obtiene un detalle de envío por su ID. | `200 OK` |
| `POST` | `/api/detalleenvio` | Registra un nuevo detalle de envío. | `201 Created` |
| `PUT` | `/api/detalleenvio/{id}` | Actualiza un detalle de envío existente. | `200 OK` |
| `DELETE` | `/api/detalleenvio/{id}` | Elimina un detalle de envío por su ID. | `204 No Content` |

**Ejemplo de payload (`POST` / `PUT` — `DetalleEnvioRequest`):**

```json
{
  "ciudad": "Bogotá",
  "telefono": "3001234567",
  "barrio": "Chapinero",
  "direccion": "Calle 53 # 10-20"
}
```

**Ejemplo de respuesta (`DetalleEnvioResponse`):**

```json
{
  "id": 1,
  "ciudad": "Bogotá",
  "telefono": "3001234567",
  "barrio": "Chapinero",
  "direccion": "Calle 53 # 10-20"
}
```

---

### Pedidos — `/api/pedidos`

| Método | Ruta | Descripción | Respuesta esperada |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/pedidos/{id}` | Obtiene un pedido por su ID, incluyendo usuario y datos de envío. | `200 OK` / `404 Not Found` |
| `GET` | `/api/pedidos/usuario/{idUsuario}` | Lista los pedidos de un usuario ordenados por fecha de creación descendente. | `200 OK` (`List<PedidoResponse>`) |
| `PUT` | `/api/pedidos/{id}/estado` | Actualiza el estado de un pedido (`PENDIENTE`, `PAGADO`, `ENVIADO`, `ENTREGADO`, `CANCELADO`). | `200 OK` / `400 Bad Request` / `404 Not Found` / `409 Conflict` |

> **Nota:** No se permite modificar el estado de un pedido que ya se encuentre en estado `CANCELADO` o `ENTREGADO` (`409 Conflict` mediante `ReglaDeNegocioException`).

**Ejemplo de payload (`PUT /api/pedidos/{id}/estado` — `CambiarEstadoRequest`):**

```json
{
  "estado": "PAGADO"
}
```

**Ejemplo de respuesta (`PedidoResponse`):**

```json
{
  "id": 1,
  "fechaCreacion": "2026-04-10T14:30:00",
  "estado": "PAGADO",
  "total": 75000.00,
  "idUsuario": 1,
  "nombreUsuario": "Laura Gómez",
  "envio": {
    "ciudad": "Bogotá",
    "telefono": "3001234567",
    "barrio": "Chapinero",
    "direccion": "Calle 53 # 10-20"
  }
}
```

---

### Detalles de Pedido — `/api/detalle_pedidos`

| Método | Ruta | Descripción | Respuesta esperada |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/detalle_pedidos` | Lista todos los detalles de pedido registrados. | `200 OK` (`List<DetallePedidoResponse>`) |
| `GET` | `/api/detalle_pedidos/{id}` | Obtiene un detalle de pedido por su ID. | `200 OK` / `404 Not Found` |
| `POST` | `/api/detalle_pedidos` | Registra un nuevo ítem asociado a un pedido, una variante de producto y un diseño. | `201 Created` / `400 Bad Request` / `409 Conflict` |

**Ejemplo de payload (`POST` — `DetallePedidoRequest`):**

```json
{
  "cantidad": 2,
  "precio_unitario": 75000,
  "disenioId": 1,
  "productoVarianteId": 1,
  "pedidoId": 1
}
```

**Ejemplo de respuesta (`DetallePedidoResponse`):**

```json
{
  "id": 1,
  "cantidad": 2,
  "precio_unitario": 75000,
  "disenio": 1,
  "productoVariante": 1,
  "pedido": 1
}
```

---

## Convenciones de Código

- **DTOs explícitos (`record` y clases estándar):** La mayoría de los contratos de entrada (`*Request`), salida (`*Response`) y error (`ErrorResponse`) se definen como `record`s inmutables de Java 17; los DTOs del módulo de usuarios (`RegistroRequest`, `LoginRequest` y `UsuarioResponse`) están implementados como clases Java estándar.
- **Mapeo explícito `aEntidad()` y `desde()`:**
  - Los DTOs de entrada de catálogo, diseño y detalles de pedido exponen el método de instancia `aEntidad()` para construir la entidad JPA correspondiente (normalizando cadenas con `.trim()` cuando aplica).
  - Los DTOs de salida exponen el método de fábrica `desde(Entidad)` para convertir entidades a respuestas JSON sin librerías de mapeo externas.
- **Sin Lombok:** El proyecto prescinde intencionalmente de Lombok. Las entidades JPA definen sus constructores, *getters* y *setters* en Java estándar, y los controladores y servicios emplean inyección de dependencias explícita por constructor.
- **Validación declarativa:** Se utiliza Jakarta Bean Validation (`@Valid`, `@NotBlank`, `@NotNull`, `@Positive`, `@Min`, `@Email`, `@Size`) directamente en los DTOs de entrada y entidades.
- **Seguridad:** `SecurityConfig` provee un bean `BCryptPasswordEncoder` (usado para cifrar contraseñas de usuarios) y configura `SecurityFilterChain` con CSRF deshabilitado y todas las rutas permitidas (`permitAll()`) mientras se completa el desarrollo de la autenticación.
- **Manejo de errores HTTP:** `ManejadorDeErrores` (`@RestControllerAdvice`) centraliza respuestas estructuradas mediante `ErrorResponse` para excepciones de dominio (`RecursoNoEncontradoException` → `404`, `RecursoDuplicadoException` → `409`, `ReglaDeNegocioException` → `409`, `NoAutorizadaException` → `401`), errores de validación (`400` con mapa `campos`), JSON inválido (`400`), violaciones de integridad (`409`) y errores no controlados (`500`). Los servicios de `Color`, `Talla`, `ImagenProducto` y `ProductoVariante` lanzan `ResponseStatusException`.
