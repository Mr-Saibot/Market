# Market - Sistema CRUD de Gestión de Mercado

## Descripción General

Market es una aplicación backend construida con Spring Boot que proporciona un sistema de gestión integral para un mercado. Incluye funcionalidades CRUD para gestionar categorías de productos, clientes, compras y productos.

## Tecnología

- **Framework:** Spring Boot 3.x
- **Lenguaje:** Java
- **Persistencia:** Spring Data JPA con Hibernate
- **Base de datos:** MySQL (configurable)
- **Build:** Maven

## Arquitectura

El proyecto sigue una estructura de capas clara:

```
controllers/ - Endpoints REST
├── CategoriaController
├── ClienteController
├── CompraController
└── ProductoController

services/ - Lógica de negocio
├── CategoriaService
├── ClienteService
├── CompraService
└── ProductoService

repositories/ - Acceso a datos
├── CategoriaRepository
├── ClienteRepository
├── CompraRepository
└── ProductoRepository

entities/ - Modelos de datos
├── Categoria
├── Cliente
├── Compra
├── ComprasProducto
├── ComprasProductoPK
└── Producto

domain/ - DTOs y mapeos
├── ClienteDTO
├── CompraDTO
├── ProductoDTO
└── Mapper
```

## Problemas Identificados

### Críticos (Bloquean compilación/ejecución)

1. **Entidades Duplicadas**
   - Existen dos versiones de `Categoria.java` en diferentes paquetes
   - `com/market/entity/Categoria.java` tiene @Id en el campo incorrecto (descripcion en lugar de idCategoria)
   - Genera conflicto en imports de controllers

2. **Dependencias Inválidas en pom.xml**
   - Línea 39: `spring-boot-starter-webmvc` no existe (debe ser `spring-boot-starter-web`)
   - Línea 49: `spring-boot-starter-data-jpa-test` no existe (debe ser `spring-boot-starter-test`)
   - Línea 52: `spring-boot-starter-webmvc-test` no existe (debe ser `spring-boot-starter-test`)

3. **Clases Incompletas**
   - `ProducService.java`: Completamente vacía
   - `ProductoController.java`: Métodos sin cerrar correctamente
   - `CompraController.java`: Incompleta
   - `CompraService.java`: Método update() sin retorno

### Moderados

4. **Configuración Incompleta**
   - `application.properties` no contiene configuración de base de datos
   - Faltan propiedades de Hibernate DDL

5. **Inconsistencia de Paquetes**
   - Controllers importan de múltiples paquetes (`com.market` y `com.snpp.market`)
   - Necesaria consolidación en un único paquete raíz

6. **Imports No Utilizados**
   - `CategoriaService`: import de Collectors sin usar
   - `CategoriaCrudRepository`: import de Optional sin usar
   - `Mapper`: import de Categoria sin usar

### Menores

7. **Typo en Nombre**
   - `ProducService.java` probablemente debería ser `ProductoService.java`

8. **Versión de Java Inestable**
   - `pom.xml` línea 28: Java 25 es experimental
   - Recomendación: usar Java 17 o 21 LTS

## Acciones Requeridas Antes de Usar

1. Resolver duplicación de entidades (mantener una sola Categoria)
2. Corregir las 3 dependencias inválidas en pom.xml
3. Completar las 4 clases incompletas
4. Consolidar estructura de paquetes
5. Configurar application.properties con credenciales de BD
6. Eliminar imports no utilizados
7. Actualizar versión de Java a 17 o 21

## Configuración de Base de Datos

Agregar a `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/market_db
spring.datasource.username=root
spring.datasource.password=password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
spring.jpa.properties.hibernate.format_sql=true

logging.level.org.hibernate.SQL=DEBUG
logging.level.org.hibernate.type.descriptor.sql.BasicBinder=TRACE
```

## Estructura de Datos

### Entidades Principales

- **Categoria**: Clasificación de productos
- **Producto**: Artículos disponibles en el mercado
- **Cliente**: Consumidores del mercado
- **Compra**: Transacciones de compra
- **ComprasProducto**: Relación muchos-a-muchos entre Compras y Productos

## Estado del Proyecto

Estado: EN DESARROLLO - No listo para producción

Necesita revisión y corrección de todos los problemas críticos antes de cualquier implementación.

## Autores

Proyecto educativo - Sistema de gestión de mercado
