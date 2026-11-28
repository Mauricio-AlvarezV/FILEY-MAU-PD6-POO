# Manejo de excepciones

El sistema FILEY utiliza excepciones para identificar errores durante las validaciones y las operaciones con PostgreSQL.

## AccesoDatosException

- Archivo: `src/main/java/filey/excepciones/AccesoDatosException.java`
- Extiende `RuntimeException`.
- Se utiliza cuando ocurre un error al establecer la conexión con PostgreSQL o ejecutar operaciones SQL.
- Es utilizada por `ConexionBD` y las clases DAO.
- Permite conservar la excepción original como causa.

## EntidadNoEncontradaException

- Archivo: `src/main/java/filey/excepciones/EntidadNoEncontradaException.java`
- Se utiliza cuando se intenta consultar, actualizar o eliminar un registro inexistente.
- Identifica la entidad y el identificador que no se encontraron.

## ValidacionException

- Archivo: `src/main/java/filey/excepciones/ValidacionException.java`
- Se utiliza para representar errores relacionados con datos que incumplen las reglas de validación del sistema.

## IllegalArgumentException

- Se utiliza en la validación del saldo disponible de los pagos.
- `PagoDAO.validarSaldoDisponible()` comprueba que la suma de los pagos no supere el costo total de la reservación.
- Si el nuevo pago supera el saldo disponible, se rechaza la operación.

## Transacciones

Las operaciones de inserción y actualización de pagos utilizan transacciones JDBC.

- `commit()`: confirma la operación cuando se ejecuta correctamente.
- `rollback()`: revierte los cambios cuando ocurre un error.

Esto evita guardar operaciones incompletas.
