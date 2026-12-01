
package filey.basedatos;

import filey.modelo.Pago;
import filey.excepciones.AccesoDatosException;
import filey.excepciones.EntidadNoEncontradaException;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PagoDAO {

    // CREATE: registrar un pago
    public void insertar(Pago pago) {

        String sql = """
                INSERT INTO pagos
                (identificador, id_reservacion, monto, fecha_pago)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection conexion = ConexionBD.obtenerConexion()) {

            conexion.setAutoCommit(false);

            try {
                validarSaldoDisponible(
                        conexion,
                        pago.getIdReservacion(),
                        pago.getMonto(),
                        0
                );

                try (PreparedStatement sentencia =
                             conexion.prepareStatement(sql)) {

                    sentencia.setInt(1, pago.getIdentificador());
                    sentencia.setInt(2, pago.getIdReservacion());
                    sentencia.setBigDecimal(3, pago.getMonto());
                    sentencia.setDate(4,
                            java.sql.Date.valueOf(pago.getFechaPago()));

                    sentencia.executeUpdate();
                }

                conexion.commit();

            } catch (SQLException | RuntimeException e) {
                conexion.rollback();
                throw e;
            }

        } catch (SQLException e) {
            throw new AccesoDatosException(
                    "Error al registrar el pago.", e);
        }
    }

    // READ: listar todos los pagos
    public List<Pago> listarTodos() {

        List<Pago> pagos = new ArrayList<>();

        String sql = """
                SELECT identificador, id_reservacion, monto, fecha_pago
                FROM pagos
                ORDER BY identificador
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                pagos.add(mapearPago(resultado));
            }

        } catch (SQLException e) {
            throw new AccesoDatosException(
                    "Error al consultar los pagos.", e);
        }

        return pagos;
    }

    // READ: buscar pago por identificador
    public Optional<Pago> buscarPorId(int identificador) {

        String sql = """
                SELECT identificador, id_reservacion, monto, fecha_pago
                FROM pagos
                WHERE identificador = ?
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, identificador);

            try (ResultSet resultado = sentencia.executeQuery()) {

                if (resultado.next()) {
                    return Optional.of(mapearPago(resultado));
                }
            }

        } catch (SQLException e) {
            throw new AccesoDatosException(
                    "Error al buscar el pago.", e);
        }

        return Optional.empty();
    }

    // READ: listar pagos de una reservacion
    public List<Pago> listarPorReservacion(int idReservacion) {

        List<Pago> pagos = new ArrayList<>();

        String sql = """
                SELECT identificador, id_reservacion, monto, fecha_pago
                FROM pagos
                WHERE id_reservacion = ?
                ORDER BY fecha_pago
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idReservacion);

            try (ResultSet resultado = sentencia.executeQuery()) {

                while (resultado.next()) {
                    pagos.add(mapearPago(resultado));
                }
            }

        } catch (SQLException e) {
            throw new AccesoDatosException(
                    "Error al consultar los pagos de la reservacion.", e);
        }

        return pagos;
    }

    // READ: listar pagos de un mes especifico
    public List<Pago> listarPorMes(int anio, int mes) {

        List<Pago> pagos = new ArrayList<>();

        YearMonth periodo = YearMonth.of(anio, mes);
        LocalDate inicio = periodo.atDay(1);
        LocalDate fin = periodo.plusMonths(1).atDay(1);

        String sql = """
                SELECT identificador, id_reservacion, monto, fecha_pago
                FROM pagos
                WHERE fecha_pago >= ? AND fecha_pago < ?
                ORDER BY fecha_pago
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setDate(1, java.sql.Date.valueOf(inicio));
            sentencia.setDate(2, java.sql.Date.valueOf(fin));

            try (ResultSet resultado = sentencia.executeQuery()) {

                while (resultado.next()) {
                    pagos.add(mapearPago(resultado));
                }
            }

        } catch (SQLException e) {
            throw new AccesoDatosException(
                    "Error al consultar los pagos del mes.", e);
        }

        return pagos;
    }

    // UPDATE: actualizar un pago
    public void actualizar(Pago pago) {

        String sql = """
                UPDATE pagos
                SET id_reservacion = ?,
                    monto = ?,
                    fecha_pago = ?
                WHERE identificador = ?
                """;

        try (Connection conexion = ConexionBD.obtenerConexion()) {

            conexion.setAutoCommit(false);

            try {
                validarSaldoDisponible(
                        conexion,
                        pago.getIdReservacion(),
                        pago.getMonto(),
                        pago.getIdentificador()
                );

                try (PreparedStatement sentencia =
                             conexion.prepareStatement(sql)) {

                    sentencia.setInt(1, pago.getIdReservacion());
                    sentencia.setBigDecimal(2, pago.getMonto());
                    sentencia.setDate(3,
                            java.sql.Date.valueOf(pago.getFechaPago()));
                    sentencia.setInt(4, pago.getIdentificador());

                    int filas = sentencia.executeUpdate();

                    if (filas == 0) {
                        throw new EntidadNoEncontradaException(
                                "Pago", pago.getIdentificador());
                    }
                }

                conexion.commit();

            } catch (SQLException | RuntimeException e) {
                conexion.rollback();
                throw e;
            }

        } catch (SQLException e) {
            throw new AccesoDatosException(
                    "Error al actualizar el pago.", e);
        }
    }

    // DELETE: eliminar un pago
    public void eliminar(int identificador) {

        String sql = """
                DELETE FROM pagos
                WHERE identificador = ?
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, identificador);

            int filas = sentencia.executeUpdate();

            if (filas == 0) {
                throw new EntidadNoEncontradaException(
                        "Pago", identificador);
            }

        } catch (SQLException e) {
            throw new AccesoDatosException(
                    "Error al eliminar el pago.", e);
        }
    }
    // READ: este en lista las reservaciones con saldo pendiente
public List<String> listarReservacionesConPagoPendiente() {

    List<String> pendientes = new ArrayList<>();                     

    String sql = """
            SELECT
                e.nombre,
                r.identificador AS id_reservacion,
                r.costo_total,
                COALESCE(SUM(p.monto), 0) AS total_pagado,
                r.costo_total - COALESCE(SUM(p.monto), 0) AS saldo_pendiente
            FROM editoriales e
            JOIN reservaciones r
                ON r.id_editorial = e.identificador
            LEFT JOIN pagos p
                ON p.id_reservacion = r.identificador
            GROUP BY
                e.identificador,
                e.nombre,
                r.identificador,
                r.costo_total
            HAVING COALESCE(SUM(p.monto), 0) < r.costo_total
            ORDER BY e.nombre
            """;

    try (Connection conexion = ConexionBD.obtenerConexion();
         PreparedStatement sentencia = conexion.prepareStatement(sql);
         ResultSet resultado = sentencia.executeQuery()) {

        while (resultado.next()) {

            String editorial = resultado.getString("nombre");
            int idReservacion = resultado.getInt("id_reservacion");
            BigDecimal costo = resultado.getBigDecimal("costo_total");
            BigDecimal pagado = resultado.getBigDecimal("total_pagado");
            BigDecimal pendiente = resultado.getBigDecimal("saldo_pendiente");

            pendientes.add(
                    "Editorial: " + editorial
                    + " | Reservacion: " + idReservacion
                    + " | Costo: $" + costo
                    + " | Pagado: $" + pagado
                    + " | Pendiente: $" + pendiente
            );
        }

    } catch (SQLException e) {
        throw new AccesoDatosException(
                "Error al consultar las reservaciones con pagos pendientes.", e);
    }

    return pendientes;
}


// READ: En lista las editoriales que ya saldaron su reservacion
public List<String> listarEditorialesConReservacionPagada() {

    List<String> editoriales = new ArrayList<>();

    String sql = """
            SELECT
                e.nombre,
                r.identificador AS id_reservacion,
                r.costo_total,
                COALESCE(SUM(p.monto), 0) AS total_pagado
            FROM editoriales e
            JOIN reservaciones r
                ON r.id_editorial = e.identificador
            LEFT JOIN pagos p
                ON p.id_reservacion = r.identificador
            GROUP BY
                e.identificador,
                e.nombre,
                r.identificador,
                r.costo_total
            HAVING COALESCE(SUM(p.monto), 0) >= r.costo_total
            ORDER BY e.nombre
            """;

    try (Connection conexion = ConexionBD.obtenerConexion();
         PreparedStatement sentencia = conexion.prepareStatement(sql);
         ResultSet resultado = sentencia.executeQuery()) {

        while (resultado.next()) {

            String editorial = resultado.getString("nombre");
            int idReservacion = resultado.getInt("id_reservacion");
            BigDecimal costo = resultado.getBigDecimal("costo_total");
            BigDecimal pagado = resultado.getBigDecimal("total_pagado");

            editoriales.add(
                    "Editorial: " + editorial
                    + " | Reservacion: " + idReservacion
                    + " | Costo: $" + costo
                    + " | Total pagado: $" + pagado
            );
        }

    } catch (SQLException e) {
        throw new AccesoDatosException(
                "Error al consultar las editoriales con reservaciones pagadas.", e);
    }

    return editoriales;
}
    // VALIDAR: comprobar que no se supere el costo total
    private void validarSaldoDisponible(
            Connection conexion,
            int idReservacion,
            BigDecimal nuevoMonto,
            int idPagoExcluir) throws SQLException {

        String sqlReservacion = """
                SELECT costo_total
                FROM reservaciones
                WHERE identificador = ?
                FOR UPDATE
                """;

        BigDecimal costoTotal;

        try (PreparedStatement sentencia =
                     conexion.prepareStatement(sqlReservacion)) {

            sentencia.setInt(1, idReservacion);

            try (ResultSet resultado = sentencia.executeQuery()) {

                if (!resultado.next()) {
                    throw new IllegalArgumentException(
                            "La reservacion indicada no existe.");
                }

                costoTotal = resultado.getBigDecimal("costo_total");
            }
        }

        if (costoTotal == null) {
            throw new IllegalArgumentException(
                    "La reservacion no tiene un costo total registrado.");
        }

        String sqlPagado = """
                SELECT COALESCE(SUM(monto), 0) AS total_pagado
                FROM pagos
                WHERE id_reservacion = ?
                AND identificador <> ?
                """;

        BigDecimal totalPagado;

        try (PreparedStatement sentencia =
                     conexion.prepareStatement(sqlPagado)) {

            sentencia.setInt(1, idReservacion);
            sentencia.setInt(2, idPagoExcluir);

            try (ResultSet resultado = sentencia.executeQuery()) {
                resultado.next();
                totalPagado = resultado.getBigDecimal("total_pagado");
            }
        }

        BigDecimal nuevoTotal = totalPagado.add(nuevoMonto);

        if (nuevoTotal.compareTo(costoTotal) > 0) {

            BigDecimal saldoDisponible =
                    costoTotal.subtract(totalPagado);

            throw new IllegalArgumentException(
                    "El pago supera el saldo pendiente. "
                    + "Saldo disponible: " + saldoDisponible);
        }
    }

    // Mapear resultado SQL a Pago
    private Pago mapearPago(ResultSet resultado) throws SQLException {

        return new Pago(
                resultado.getInt("identificador"),
                resultado.getInt("id_reservacion"),
                resultado.getBigDecimal("monto"),
                resultado.getDate("fecha_pago").toLocalDate()
        );
    }
}
