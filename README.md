# FILEY - Sistema de gestión de stands y pagos

Proyecto desarrollado para la asignatura de Programación Orientada a Objetos. El sistema permite administrar stands, editoriales, reservaciones y pagos de la Feria Internacional de la Lectura Yucatán (FILEY).

## Descripción

La aplicación permite realizar operaciones CRUD sobre las entidades principales y registrar pagos parciales asociados a las reservaciones.

Funcionalidades:
- Registrar, consultar, actualizar y eliminar stands.
- Administrar editoriales y reservaciones.
- Calcular automáticamente el costo total y la fecha límite de pago.
- Registrar pagos parciales.
- Consultar pagos por identificador, reservación y mes.
- Actualizar y eliminar pagos.
- Validar que los pagos acumulados no superen el costo de la reservación.

## Tecnologías

- Java 17
- Maven
- PostgreSQL
- Neon
- JDBC

## Arquitectura

El proyecto utiliza MVC y DAO.

- **Modelo:** representa Stand, Editorial, Reservacion y Pago.
- **Controlador:** coordina las operaciones y validaciones.
- **DAO:** realiza operaciones CRUD y consultas JDBC.
- **Vista:** menús interactivos en la terminal mediante Main.
- **Base de datos:** almacena las entidades y sus relaciones.

Las operaciones de pagos utilizan transacciones para mantener la consistencia de los datos.
## Estructura del proyecto

```text
src/main/java/filey/
├── basedatos/
├── controlador/
├── excepciones/
├── modelo/
└── Main.java

database/
├── schema.sql
├── datos_prueba.sql
└── migracion_pd6.sql

docs/
├── diagrama_ER.md
├── diagrama_clases.md
└── excepciones.md


```

## Configuración de la base de datos

Se necesita PostgreSQL.

Para una instalación desde cero, ejecutar los archivos SQL en este orden:

1. `database/schema.sql`
2. `database/datos_prueba.sql`
3. `database/migracion_pd6.sql`

Si la base de datos ya tiene aplicada la migración PD6, no es necesario ejecutarla nuevamente.

## Variables de entorno

Configurar las credenciales de PostgreSQL:

```bash
export DB_URL='jdbc:postgresql://TU_HOST/TU_BASE_DE_DATOS?sslmode=require'
export DB_USER='TU_USUARIO'
read -rsp "Contrasena de PostgreSQL: " DB_PASSWORD
echo
export DB_PASSWORD
```

No subir credenciales al repositorio.

## Compilación y ejecución

Compilar:

```bash
mvn clean compile
```

Ejecutar:

```bash
mvn exec:java
```

## Documentación

- [Diagrama de clases](docs/diagrama_clases.md)
- [Diagrama entidad-relación](docs/diagrama_ER.md)
- [Manejo de excepciones](docs/excepciones.md)
- [Migración de la base de datos](database/migracion_pd6.sql)

## Autor

Mauricio Alvarez
