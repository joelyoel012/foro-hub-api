# Foro Hub API

API REST desarrollada con Spring Boot para la gestion de un foro de discusiones. Proyecto final del programa Oracle Next Education (ONE) de Alura Latam.

## Descripcion

Foro Hub es una API REST que permite gestionar topicos de discusion en un foro. Los usuarios pueden crear, listar, actualizar y eliminar topicos. La API cuenta con autenticacion JWT y documentacion interactiva con Swagger.

## Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 3.5.11**
- **Spring Security** - Autenticacion y autorizacion
- **JWT (Java-JWT 4.5.1)** - Tokens de autenticacion
- **Spring Data JPA** - Persistencia de datos
- **MySQL** - Base de datos
- **Flyway** - Migraciones de base de datos
- **Lombok** - Reduccion de codigo boilerplate
- **SpringDoc OpenAPI** - Documentacion de la API
- **Maven** - Gestion de dependencias

## Requisitos Previos

- Java 17 o superior
- MySQL 8.0 o superior
- Maven 3.6 o superior

## Configuracion de la Base de Datos

1. Crear una base de datos en MySQL:

```sql
CREATE DATABASE foro_api;
```

2. Configurar las credenciales en `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost/foro_api
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contrasena
```

3. Las tablas se crearan automaticamente mediante Flyway al iniciar la aplicacion.

## Instalacion y Ejecucion

1. Clonar el repositorio:

```bash
git clone https://github.com/joelyoel012/foro-hub-api.git
cd foro-hub-api
```

2. Configurar las variables de entorno (opcional):

```bash
export JWT_SECRET=tu_clave_secreta_segura
```

3. Compilar el proyecto:

```bash
./mvnw clean install
```

4. Ejecutar la aplicacion:

```bash
./mvnw spring-boot:run
```

La aplicacion estara disponible en `http://localhost:8080`

## Documentacion de la API

Una vez que la aplicacion este en ejecucion, puedes acceder a la documentacion interactiva de Swagger en:

```
http://localhost:8080/swagger-ui.html
```

## Endpoints Principales

### Autenticacion

- `POST /login` - Autenticar usuario y obtener token JWT

### Topicos

- `POST /topicos` - Crear un nuevo topico (requiere autenticacion)
- `GET /topicos` - Listar todos los topicos con paginacion (requiere autenticacion)
- `GET /topicos/{id}` - Obtener detalles de un topico especifico (requiere autenticacion)
- `PUT /topicos/{id}` - Actualizar un topico existente (requiere autenticacion)
- `DELETE /topicos/{id}` - Eliminar un topico (requiere autenticacion)

## Estructura del Proyecto

```
src/
├── main/
│   ├── java/
│   │   └── com/aluracursos/foro_hub_api/
│   │       ├── controller/          # Controladores REST
│   │       ├── domain/              # Entidades y logica de negocio
│   │       │   ├── topico/
│   │       │   └── usuario/
│   │       └── infra/               # Configuracion de infraestructura
│   │           ├── exceptions/      # Manejo de excepciones
│   │           ├── security/        # Configuracion de seguridad
│   │           └── springdoc/       # Configuracion de Swagger
│   └── resources/
│       ├── application.properties   # Configuracion de la aplicacion
│       └── db/migration/            # Scripts de migracion de BD
```

## Seguridad

La API utiliza JWT (JSON Web Tokens) para la autenticacion. Para acceder a los endpoints protegidos:

1. Realizar login en `/login` con credenciales validas
2. Obtener el token JWT de la respuesta
3. Incluir el token en el header `Authorization: Bearer {token}` en las siguientes peticiones

## Modelo de Datos

### Topico

- `id` - Identificador unico
- `titulo` - Titulo del topico
- `mensaje` - Contenido del mensaje
- `fechaCreacion` - Fecha de creacion
- `status` - Estado del topico
- `autor` - Autor del topico
- `curso` - Curso relacionado

### Usuario

- `id` - Identificador unico
- `login` - Nombre de usuario
- `contrasena` - Contrasena encriptada

## Autor

Joel - [GitHub](https://github.com/joelyoel012)

## Licencia

Este proyecto fue desarrollado como parte del programa Oracle Next Education (ONE) de Alura Latam.

