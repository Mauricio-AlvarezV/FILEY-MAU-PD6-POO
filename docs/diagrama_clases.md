# Diagrama de Clases UML

El sistema utiliza el patrón MVC y el patrón DAO para separar los modelos, controladores y operaciones de persistencia en PostgreSQL.

## Diagrama

```mermaid
classDiagram
    direction TB

    class Main {
        +main(String[] args) void
    }

    class Stand {
        -int identificador
        -double ancho
        -double largo
        -double precioPorMetroCuadrado
        -EstadoStand estado
        +calcularArea() double
        +calcularPrecio() double
    }

    class Editorial {
        -int identificador
        -String nombre
        -String correo
    }

    class Reservacion {
        -int identificador
        -int idStand
        -int idEditorial
        -LocalDate fechaReservacion
    }

    class Pago {
        -int identificador
        -int idReservacion
        -BigDecimal monto
        -LocalDate fechaPago
    }

    class EstadoStand {
        <<enumeration>>
        DISPONIBLE
        RESERVADO
        VENDIDO
    }

    class StandController {
        -StandDAO standDAO
        +registrarStand(Stand) void
        +listarStands() List
        +buscarStand(int) Stand
        +actualizarStand(Stand) void
        +eliminarStand(int) void
    }

    class EditorialController {
        -EditorialDAO editorialDAO
        +registrarEditorial(Editorial) void
        +listarEditoriales() List
        +buscarEditorial(int) Editorial
        +actualizarEditorial(Editorial) void
        +eliminarEditorial(int) void
    }

    class ReservacionController {
        -ReservacionDAO reservacionDAO
        +registrarReservacion(Reservacion) void
        +listarReservaciones() List
        +buscarReservacion(int) Reservacion
        +actualizarReservacion(Reservacion) void
        +eliminarReservacion(int) void
    }

    class PagoController {
        -PagoDAO pagoDAO
        +registrarPago(Pago) void
        +listarPagos() List
        +buscarPago(int) Pago
        +listarPagosPorReservacion(int) List
        +listarPagosPorMes(int, int) List
        +actualizarPago(Pago) void
        +eliminarPago(int) void
    }

    class StandDAO {
        +insertar(Stand) void
        +listarTodos() List
        +buscarPorId(int) Optional
        +actualizar(Stand) void
        +eliminar(int) void
    }

    class EditorialDAO {
        +insertar(Editorial) void
        +listarTodos() List
        +buscarPorId(int) Optional
        +actualizar(Editorial) void
        +eliminar(int) void
    }

    class ReservacionDAO {
        +insertar(Reservacion) void
        +listarTodos() List
        +buscarPorId(int) Optional
        +actualizar(Reservacion) void
        +eliminar(int) void
    }

    class PagoDAO {
        +insertar(Pago) void
        +listarTodos() List
        +buscarPorId(int) Optional
        +listarPorReservacion(int) List
        +listarPorMes(int, int) List
        +actualizar(Pago) void
        +eliminar(int) void
        -validarSaldoDisponible(Connection, int, BigDecimal, int) void
    }

    class ConexionBD {
        +obtenerConexion() Connection
    }

    class AccesoDatosException
    class EntidadNoEncontradaException
    class ValidacionException

    Main ..> ConexionBD : comprueba conexion
    Main ..> StandController : utiliza
    Main ..> EditorialController : utiliza
    Main ..> ReservacionController : utiliza
    Main ..> PagoController : utiliza

    StandController --> StandDAO : utiliza
    EditorialController --> EditorialDAO : utiliza
    ReservacionController --> ReservacionDAO : utiliza
    PagoController --> PagoDAO : utiliza

    StandDAO ..> ConexionBD : obtiene conexion
    EditorialDAO ..> ConexionBD : obtiene conexion
    ReservacionDAO ..> ConexionBD : obtiene conexion
    PagoDAO ..> ConexionBD : obtiene conexion

    Stand --> EstadoStand : utiliza

    Pago --> Reservacion : pertenece a
    Reservacion --> Stand : referencia
    Reservacion --> Editorial : referencia

    StandDAO ..> AccesoDatosException : errores SQL
    EditorialDAO ..> AccesoDatosException : errores SQL
    ReservacionDAO ..> AccesoDatosException : errores SQL
    PagoDAO ..> AccesoDatosException : errores SQL
    ConexionBD ..> AccesoDatosException : errores de conexion

    PagoController ..> EntidadNoEncontradaException : busqueda
    ReservacionController ..> EntidadNoEncontradaException : busqueda


```
