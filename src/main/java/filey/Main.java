package filey;

import filey.basedatos.ConexionBD;
import filey.basedatos.StandDAO;
import filey.basedatos.EditorialDAO;
import filey.basedatos.ReservacionDAO;

import filey.controlador.StandController;
import filey.controlador.EditorialController;
import filey.controlador.ReservacionController;

import filey.modelo.Stand;
import filey.modelo.Editorial;
import filey.modelo.Reservacion;
import filey.modelo.EstadoStand;

import java.sql.Connection;
import java.time.LocalDate;
import java.util.Scanner;

import filey.basedatos.PagoDAO;
import filey.controlador.PagoController;
import filey.modelo.Pago;

import java.math.BigDecimal;
public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static StandController standController;
    private static EditorialController editorialController;
    private static ReservacionController reservacionController;
    private static PagoController pagoController;

    public static void main(String[] args) {

        // Comprobar conexion con PostgreSQL
        try (Connection conexion = ConexionBD.obtenerConexion()) {
            System.out.println("Conexion exitosa con PostgreSQL.");
        } catch (Exception e) {
            System.out.println("No se pudo conectar con la base de datos.");
            System.out.println("Detalle: " + e.getMessage());
            return;
        }

        // Inicializar controladores
        standController = new StandController(new StandDAO());
        editorialController = new EditorialController(new EditorialDAO());
        reservacionController = new ReservacionController(new ReservacionDAO());
        pagoController = new PagoController(new PagoDAO());

        int opcion;

        do {
            System.out.println("\n========== SISTEMA FILEY ==========");
            System.out.println("1. Gestionar stands");
            System.out.println("2. Gestionar editoriales");
            System.out.println("3. Gestionar reservaciones");
            System.out.println("4. Gestionar pagos");
            System.out.println("0. Salir");
            System.out.print("Selecciona una opcion: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1 -> menuStands();
                case 2 -> menuEditoriales();
                case 3 -> menuReservaciones();
                case 4 -> menuPagos();
                case 0 -> System.out.println("Programa finalizado.");
                default -> System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);

        scanner.close();
    }

    // ==================== MENU DE STANDS ====================

    private static void menuStands() {

        int opcion;

        do {
            System.out.println("\n========== GESTION DE STANDS ==========");
            System.out.println("1. Registrar stand");
            System.out.println("2. Listar stands");
            System.out.println("3. Buscar stand");
            System.out.println("4. Actualizar stand");
            System.out.println("5. Eliminar stand");
            System.out.println("0. Regresar");
            System.out.print("Selecciona una opcion: ");

            opcion = leerEntero();

            try {
                switch (opcion) {
                    case 1 -> registrarStand();
                    case 2 -> standController.listarStands()
                            .forEach(System.out::println);
                    case 3 -> buscarStand();
                    case 4 -> actualizarStand();
                    case 5 -> eliminarStand();
                    case 0 -> System.out.println("Regresando al menu principal.");
                    default -> System.out.println("Opcion no valida.");
                }
            } catch (RuntimeException e) {
                mostrarError(e);
            }

        } while (opcion != 0);
    }

    private static void registrarStand() {

        System.out.println("\n--- REGISTRAR STAND ---");

        System.out.print("Identificador: ");
        int id = leerEntero();

        System.out.print("Ancho en metros: ");
        double ancho = leerDouble();

        System.out.print("Largo en metros: ");
        double largo = leerDouble();

        System.out.print("Precio por metro cuadrado: ");
        double precio = leerDouble();

        EstadoStand estado = leerEstado();

        Stand stand = new Stand(id, ancho, largo, precio, estado);

        standController.registrarStand(stand);

        System.out.println("Stand registrado correctamente.");
    }

    private static void buscarStand() {

        System.out.print("Identificador del stand: ");
        int id = leerEntero();

        System.out.println(standController.buscarStand(id));
    }

    private static void actualizarStand() {

        System.out.println("\n--- ACTUALIZAR STAND ---");

        System.out.print("Identificador: ");
        int id = leerEntero();

        System.out.print("Nuevo ancho: ");
        double ancho = leerDouble();

        System.out.print("Nuevo largo: ");
        double largo = leerDouble();

        System.out.print("Nuevo precio por metro cuadrado: ");
        double precio = leerDouble();

        EstadoStand estado = leerEstado();

        Stand stand = new Stand(id, ancho, largo, precio, estado);

        standController.actualizarStand(stand);

        System.out.println("Stand actualizado correctamente.");
    }

    private static void eliminarStand() {

        System.out.print("Identificador del stand: ");
        int id = leerEntero();

        standController.eliminarStand(id);

        System.out.println("Stand eliminado correctamente.");
    }

    // ==================== MENU DE EDITORIALES ====================

    private static void menuEditoriales() {

        int opcion;

        do {
            System.out.println("\n========== GESTION DE EDITORIALES ==========");
            System.out.println("1. Registrar editorial");
            System.out.println("2. Listar editoriales");
            System.out.println("3. Buscar editorial");
            System.out.println("4. Actualizar editorial");
            System.out.println("5. Eliminar editorial");
            System.out.println("0. Regresar");
            System.out.print("Selecciona una opcion: ");

            opcion = leerEntero();

            try {
                switch (opcion) {
                    case 1 -> registrarEditorial();
                    case 2 -> editorialController.listarEditoriales()
                            .forEach(System.out::println);
                    case 3 -> buscarEditorial();
                    case 4 -> actualizarEditorial();
                    case 5 -> eliminarEditorial();
                    case 0 -> System.out.println("Regresando al menu principal.");
                    default -> System.out.println("Opcion no valida.");
                }
            } catch (RuntimeException e) {
                mostrarError(e);
            }

        } while (opcion != 0);
    }

    private static void registrarEditorial() {

        System.out.println("\n--- REGISTRAR EDITORIAL ---");

        System.out.print("Identificador: ");
        int id = leerEntero();

        System.out.print("Nombre: ");
        String nombre = leerTexto();

        System.out.print("Correo: ");
        String correo = leerTexto();

        Editorial editorial = new Editorial(id, nombre, correo);

        editorialController.registrarEditorial(editorial);

        System.out.println("Editorial registrada correctamente.");
    }

    private static void buscarEditorial() {

        System.out.print("Identificador de la editorial: ");
        int id = leerEntero();

        System.out.println(editorialController.buscarEditorial(id));
    }

    private static void actualizarEditorial() {

        System.out.println("\n--- ACTUALIZAR EDITORIAL ---");

        System.out.print("Identificador: ");
        int id = leerEntero();

        System.out.print("Nuevo nombre: ");
        String nombre = leerTexto();

        System.out.print("Nuevo correo: ");
        String correo = leerTexto();

        Editorial editorial = new Editorial(id, nombre, correo);

        editorialController.actualizarEditorial(editorial);

        System.out.println("Editorial actualizada correctamente.");
    }

    private static void eliminarEditorial() {

        System.out.print("Identificador de la editorial: ");
        int id = leerEntero();

        editorialController.eliminarEditorial(id);

        System.out.println("Editorial eliminada correctamente.");
    }

    // ==================== MENU DE RESERVACIONES ====================

    private static void menuReservaciones() {

        int opcion;

        do {
            System.out.println("\n========== GESTION DE RESERVACIONES ==========");
            System.out.println("1. Registrar reservacion");
            System.out.println("2. Listar reservaciones");
            System.out.println("3. Buscar reservacion");
            System.out.println("4. Actualizar reservacion");
            System.out.println("5. Eliminar reservacion");
            System.out.println("0. Regresar");
            System.out.print("Selecciona una opcion: ");

            opcion = leerEntero();

            try {
                switch (opcion) {
                    case 1 -> registrarReservacion();
                    case 2 -> reservacionController.listarReservaciones()
                            .forEach(System.out::println);
                    case 3 -> buscarReservacion();
                    case 4 -> actualizarReservacion();
                    case 5 -> eliminarReservacion();
                    case 0 -> System.out.println("Regresando al menu principal.");
                    default -> System.out.println("Opcion no valida.");
                }
            } catch (RuntimeException e) {
                mostrarError(e);
            }

        } while (opcion != 0);
    }

    private static void registrarReservacion() {

        System.out.println("\n--- REGISTRAR RESERVACION ---");

        System.out.print("Identificador: ");
        int id = leerEntero();

        System.out.print("Identificador del stand: ");
        int idStand = leerEntero();

        System.out.print("Identificador de la editorial: ");
        int idEditorial = leerEntero();

        System.out.print("Fecha (AAAA-MM-DD): ");
        LocalDate fecha = leerFecha();

        Reservacion reservacion = new Reservacion(
                id, idStand, idEditorial, fecha
        );

        reservacionController.registrarReservacion(reservacion);

        System.out.println("Reservacion registrada correctamente.");
    }

    private static void buscarReservacion() {

        System.out.print("Identificador de la reservacion: ");
        int id = leerEntero();

        System.out.println(reservacionController.buscarReservacion(id));
    }

    private static void actualizarReservacion() {

        System.out.println("\n--- ACTUALIZAR RESERVACION ---");

        System.out.print("Identificador: ");
        int id = leerEntero();

        System.out.print("Nuevo identificador del stand: ");
        int idStand = leerEntero();

        System.out.print("Nuevo identificador de la editorial: ");
        int idEditorial = leerEntero();

        System.out.print("Nueva fecha (AAAA-MM-DD): ");
        LocalDate fecha = leerFecha();

        Reservacion reservacion = new Reservacion(
                id, idStand, idEditorial, fecha
        );

        reservacionController.actualizarReservacion(reservacion);

        System.out.println("Reservacion actualizada correctamente.");
    }

    private static void eliminarReservacion() {

        System.out.print("Identificador de la reservacion: ");
        int id = leerEntero();

        reservacionController.eliminarReservacion(id);

        System.out.println("Reservacion eliminada correctamente.");
    }
    // ==================== MENU DE PAGOS ====================

private static void menuPagos() {

    int opcion;

    do {
        System.out.println("\n========== GESTION DE PAGOS ==========");
        System.out.println("1. Registrar pago o abono");
        System.out.println("2. Listar todos los pagos");
        System.out.println("3. Buscar pago por identificador");
        System.out.println("4. Consultar pagos de una reservacion");
        System.out.println("5. Consultar pagos de un mes");
        System.out.println("6. Actualizar pago");
        System.out.println("7. Eliminar pago");
        System.out.println("0. Regresar");
        System.out.print("Selecciona una opcion: ");

        opcion = leerEntero();

        try {
            switch (opcion) {
                case 1 -> registrarPago();
                case 2 -> pagoController.listarPagos()
                        .forEach(System.out::println);
                case 3 -> buscarPago();
                case 4 -> consultarPagosReservacion();
                case 5 -> consultarPagosMes();
                case 6 -> actualizarPago();
                case 7 -> eliminarPago();
                case 0 -> System.out.println(
                        "Regresando al menu principal.");
                default -> System.out.println("Opcion no valida.");
            }
        } catch (RuntimeException e) {
            mostrarError(e);
        }

    } while (opcion != 0);
}

// Registrar pago o abono
private static void registrarPago() {

    System.out.println("\n--- REGISTRAR PAGO ---");

    System.out.print("Identificador del pago: ");
    int id = leerEntero();

    System.out.print("Identificador de la reservacion: ");
    int idReservacion = leerEntero();

    System.out.print("Monto del pago: ");
    BigDecimal monto = leerBigDecimal();

    System.out.print("Fecha de pago (AAAA-MM-DD): ");
    LocalDate fecha = leerFecha();

    Pago pago = new Pago(id, idReservacion, monto, fecha);

    pagoController.registrarPago(pago);

    System.out.println("Pago registrado correctamente.");
}

// Buscar pago
private static void buscarPago() {

    System.out.print("Identificador del pago: ");
    int id = leerEntero();

    System.out.println(pagoController.buscarPago(id));
}

// Consultar pagos de una reservacion
private static void consultarPagosReservacion() {

    System.out.print("Identificador de la reservacion: ");
    int idReservacion = leerEntero();

    pagoController.listarPagosPorReservacion(idReservacion)
            .forEach(System.out::println);
}

// Consultar pagos de un mes
private static void consultarPagosMes() {

    System.out.print("Anio: ");
    int anio = leerEntero();

    System.out.print("Mes (1-12): ");
    int mes = leerEntero();

    pagoController.listarPagosPorMes(anio, mes)
            .forEach(System.out::println);
}

// Actualizar pago
private static void actualizarPago() {

    System.out.println("\n--- ACTUALIZAR PAGO ---");

    System.out.print("Identificador del pago: ");
    int id = leerEntero();

    System.out.print("Nuevo identificador de reservacion: ");
    int idReservacion = leerEntero();

    System.out.print("Nuevo monto: ");
    BigDecimal monto = leerBigDecimal();

    System.out.print("Nueva fecha (AAAA-MM-DD): ");
    LocalDate fecha = leerFecha();

    Pago pago = new Pago(id, idReservacion, monto, fecha);

    pagoController.actualizarPago(pago);

    System.out.println("Pago actualizado correctamente.");
}

// Eliminar pago
private static void eliminarPago() {

    System.out.print("Identificador del pago: ");
    int id = leerEntero();

    pagoController.eliminarPago(id);

    System.out.println("Pago eliminado correctamente.");
}

    // ==================== METODOS AUXILIARES ====================

    private static int leerEntero() {

        while (true) {
            try {
                int valor = Integer.parseInt(scanner.nextLine().trim());
                return valor;
            } catch (NumberFormatException e) {
                System.out.print("Ingresa un numero entero valido: ");
            }
        }
    }

    private static double leerDouble() {

        while (true) {
            try {
                double valor = Double.parseDouble(
                        scanner.nextLine().trim()
                );

                if (!Double.isFinite(valor)) {
                    throw new NumberFormatException();
                }

                return valor;

            } catch (NumberFormatException e) {
                System.out.print("Ingresa un numero valido: ");
            }
        }
    }
    private static BigDecimal leerBigDecimal() {

    while (true) {
        try {
            BigDecimal valor = new BigDecimal(
                    scanner.nextLine().trim()
            );

            if (valor.compareTo(BigDecimal.ZERO) <= 0) {
                throw new NumberFormatException();
            }

            return valor;

        } catch (NumberFormatException e) {
            System.out.print(
                    "Ingresa un monto valido mayor que cero: "
            );
        }
    }
}

    private static String leerTexto() {
        return scanner.nextLine().trim();
    }

    private static LocalDate leerFecha() {

        while (true) {
            try {
                return LocalDate.parse(scanner.nextLine().trim());
            } catch (Exception e) {
                System.out.print("Fecha invalida. Usa el formato AAAA-MM-DD: ");
            }
        }
    }

    private static EstadoStand leerEstado() {

        while (true) {
            System.out.println("Estados disponibles:");

            for (EstadoStand estado : EstadoStand.values()) {
                System.out.println("- " + estado);
            }

            System.out.print("Estado: ");
            String entrada = leerTexto().toUpperCase();

            try {
                return EstadoStand.valueOf(entrada);
            } catch (IllegalArgumentException e) {
                System.out.println("Estado no valido.");
            }
        }
    }

    private static void mostrarError(RuntimeException e) {
        System.out.println("\nNo se pudo completar la operacion.");
        System.out.println("Detalle: " + e.getMessage());
    }
}

//npg_exGV5C0LztuS NEON