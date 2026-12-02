# Blank Space API

> Backend REST para la plataforma e-commerce **Blank Space**, dedicada a la venta de prendas personalizables con gestión de catálogo, variantes (talla, color e imagen), diseños adicionales, usuarios y pedidos.

<p align="center">
  <img src="https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 17" />
  <img src="https://img.shields.io/badge/Spring_Boot-4.2.0-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" alt="Spring Boot 4.2.0" />
  <img src="https://img.shields.io/badge/PostgreSQL-Database-4169E1?style=for-the-badge&logo=postgresql&logoColor=white" alt="PostgreSQL" />
  <img src="https://img.shields.io/badge/Swagger-2.4.46-85EA2D?style=for-the-badge&logo=swagger&logoColor=black" alt="Swagger 2.4.46" />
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
| **Base de Datos** | PostgreSQL (`org.postgresql:postgresql`) | `runtime` |
| **Documentación API** | Swagger (`io.swagger:swagger-codegen-maven-plugin`) | `2.4.46` |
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
    │   │   ├── controller/                     # Controladores REST (endpoints HTTP y validación @Valid)
    │   │   │   ├── ColorController.java
    │   │   │   ├── DetalleEnvioController.java
    │   │   │   ├── TallaController.java
    │   │   │   └── UsuarioController.java      # En construcción
    │   │   ├── dto/                            # Java Records para contratos JSON (Request, Response, Error)
    │   │   │   ├── ColorRequest.java
    │   │   │   ├── ColorResponse.java
    │   │   │   ├── DetalleEnvioRequest.java
    │   │   │   ├── DetalleEnvioResponse.java
    │   │   │   ├── ErrorResponse.java
    │   │   │   ├── TallaRequest.java
    │   │   │   ├── TallaResponse.java
    │   │   │   └── UsuarioResponse.java        # En construcción
    │   │   ├── exceptions/                     # Manejo centralizado de excepciones (@RestControllerAdvice)
    │   │   │   └── ManejadorDeErrores.java     # Estructura base preparada
    │   │   ├── model/                          # Entidades JPA mapeadas a tablas de PostgreSQL
    │   │   │   ├── Color.java
    │   │   │   ├── DetalleEnvio.java
    │   │   │   ├── Talla.java
    │   │   │   └── Usuario.java                # En construcción
    │   │   ├── repository/                     # Interfaces Spring Data JPA para acceso a datos
    │   │   │   ├── ColorRepository.java
    │   │   │   ├── DetalleEnvioRepository.java
    │   │   │   ├── TallaRepository.java
    │   │   │   └── UsuarioRepository.java      # En construcción
    │   │   └── service/                        # Lógica de negocio, reglas de unicidad y mapeo DTO ↔ Entidad
    │   │       ├── ColorService.java
    │   │       ├── DetalleEnvioService.java
    │   │       ├── TallaService.java
    │   │       └── UsuarioService.java         # En construcción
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
| `Color` | Implementada | Entidad JPA, repositorio, servicio, DTOs y controlador CRUD completo (`/api/colores`). |
| `Talla` | Implementada | Entidad JPA, repositorio, servicio, DTOs y controlador CRUD completo (`/api/tallas`). |
| `detalle_envio` | Implementada | Entidad JPA, repositorio, servicio, DTOs y controlador CRUD completo (`/api/detalleenvio`). |
| `Usuario` | En construcción | Clases creadas (`Usuario`, `UsuarioRepository`, `UsuarioService`, `UsuarioController`, `UsuarioResponse`) pendientes de implementación. |
| `Rol` | Pendiente | Definida en el MER. |
| `Categoria_prenda` | Pendiente | Definida en el MER. |
| `Producto` | Pendiente | Definida en el MER. |
| `imagen_producto` | Pendiente | Definida en el MER. |
| `Producto_variante` | Pendiente | Definida en el MER. |
| `Categoria_disenio` | Pendiente | Definida en el MER. |
| `Disenio` | Pendiente | Definida en el MER. |
| `Pedido` | Pendiente | Definida en el MER. |
| `detalle_pedido` | Pendiente | Definida en el MER. |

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

> **Nota:** Hibernate está configurado con `spring.jpa.hibernate.ddl-auto=update`, por lo que creará y actualizará automáticamente las tablas de las entidades implementadas al iniciar el servidor.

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

---

## Endpoints Disponibles

A continuación se documentan únicamente los endpoints actualmente expuestos por los controladores implementados en el repositorio (`ColorController`, `TallaController` y `DetalleEnvioController`).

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

## Convenciones de Código

- **Java Records para DTOs:** Todas las estructuras de entrada (`*Request`), salida (`*Response`) y error (`ErrorResponse`) se definen como `record`s inmutables de Java 17.
- **Mapeo explícito `aEntidad()` y `desde()`:**
  - Los DTOs de entrada exponen el método de instancia `aEntidad()` para construir la entidad JPA correspondiente (normalizando cadenas con `.trim()` cuando aplica).
  - Los DTOs de salida exponen el método de fábrica estático `desde(Entidad)` para convertir entidades a respuestas JSON sin librerías de mapeo externas.
- **Sin Lombok:** El proyecto prescinde intencionalmente de Lombok. Las entidades JPA definen sus constructores, *getters* y *setters* en Java estándar, y los controladores y servicios emplean inyección de dependencias explícita por constructor.
- **Validación declarativa:** Se utiliza Jakarta Bean Validation (`@Valid`, `@NotBlank`, `@Size`) directamente en los `record`s de entrada y entidades.
- **Manejo de errores HTTP:** Los servicios lanzan `ResponseStatusException` con el código HTTP correspondiente (`404 NOT_FOUND` cuando no se encuentra un recurso y `409 CONFLICT` ante duplicados). Además, el proyecto cuenta con la estructura base de `ManejadorDeErrores` (`@RestControllerAdvice`) y `ErrorResponse` para centralizar el formato de respuestas de error.
