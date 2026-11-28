package filey.basedatos;

import filey.modelo.Reservacion;
import filey.excepciones.AccesoDatosException;
import filey.excepciones.EntidadNoEncontradaException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ReservacionDAO {

    // CREATE
    public void insertar(Reservacion reservacion) {

        String sql = """
                INSERT INTO reservaciones
                (identificador, id_stand, id_editorial, fecha_reservacion)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, reservacion.getIdentificador());
            sentencia.setInt(2, reservacion.getIdStand());
            sentencia.setInt(3, reservacion.getIdEditorial());
            sentencia.setDate(
                    4, java.sql.Date.valueOf(reservacion.getFechaReservacion()));

            sentencia.executeUpdate();

        } catch (SQLException e) {
            throw new AccesoDatosException(
                    "Error al insertar la reservacion. Comprueba que existan el stand y la editorial.",
                    e);
        }
    }

    // READ: listar todas
    public List<Reservacion> listarTodos() {

        List<Reservacion> reservaciones = new ArrayList<>();

        String sql = """
                SELECT identificador, id_stand,
                       id_editorial, fecha_reservacion
                FROM reservaciones
                ORDER BY identificador
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                reservaciones.add(mapearReservacion(resultado));
            }

        } catch (SQLException e) {
            throw new AccesoDatosException(
                    "Error al consultar las reservaciones.", e);
        }

        return reservaciones;
    }

    // READ: buscar por identificador
    public Optional<Reservacion> buscarPorId(int identificador) {

        String sql = """
                SELECT identificador, id_stand,
                       id_editorial, fecha_reservacion
                FROM reservaciones
                WHERE identificador = ?
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, identificador);

            try (ResultSet resultado = sentencia.executeQuery()) {

                if (resultado.next()) {
                    return Optional.of(mapearReservacion(resultado));
                }
            }

        } catch (SQLException e) {
            throw new AccesoDatosException(
                    "Error al buscar la reservacion.", e);
        }

        return Optional.empty();
    }

    // UPDATE
    public void actualizar(Reservacion reservacion) {

        String sql = """
                UPDATE reservaciones
                SET id_stand = ?,
                    id_editorial = ?,
                    fecha_reservacion = ?
                WHERE identificador = ?
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, reservacion.getIdStand());
            sentencia.setInt(2, reservacion.getIdEditorial());
            sentencia.setDate(
                    3, java.sql.Date.valueOf(reservacion.getFechaReservacion()));
            sentencia.setInt(4, reservacion.getIdentificador());

            int filas = sentencia.executeUpdate();

            if (filas == 0) {
                throw new EntidadNoEncontradaException(
                        "Reservacion", reservacion.getIdentificador());
            }

        } catch (SQLException e) {
            throw new AccesoDatosException(
                    "Error al actualizar la reservacion.", e);
        }
    }

    // DELETE
    public void eliminar(int identificador) {

        String sql = """
                DELETE FROM reservaciones
                WHERE identificador = ?
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, identificador);

            int filas = sentencia.executeUpdate();

            if (filas == 0) {
                throw new EntidadNoEncontradaException(
                        "Reservacion", identificador);
            }

        } catch (SQLException e) {
            throw new AccesoDatosException(
                    "Error al eliminar la reservacion.", e);
        }
    }

    // Mapear resultado SQL a Reservacion
    private Reservacion mapearReservacion(ResultSet resultado)
            throws SQLException {

        LocalDate fecha = resultado.getDate("fecha_reservacion").toLocalDate();

        return new Reservacion(
                resultado.getInt("identificador"),
                resultado.getInt("id_stand"),
                resultado.getInt("id_editorial"),
                fecha
        );
    }
}
