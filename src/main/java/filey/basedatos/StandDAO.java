package filey.basedatos;

import filey.modelo.Stand;
import filey.modelo.EstadoStand;
import filey.excepciones.AccesoDatosException;
import filey.excepciones.EntidadNoEncontradaException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StandDAO {

    // CREATE: insertar un stand
    public void insertar(Stand stand) {

        String sql = """
                INSERT INTO stands
                (identificador, ancho, largo,
                 precio_por_metro_cuadrado, estado)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, stand.getIdentificador());
            sentencia.setDouble(2, stand.getAncho());
            sentencia.setDouble(3, stand.getLargo());
            sentencia.setDouble(4, stand.getPrecioPorMetroCuadrado());
            sentencia.setString(5, stand.getEstado().name());

            sentencia.executeUpdate();

        } catch (SQLException e) {
            throw new AccesoDatosException(
                    "Error al insertar el stand.", e);
        }
    }

    // READ: listar todos los stands
    public List<Stand> listarTodos() {

        List<Stand> stands = new ArrayList<>();

        String sql = """
                SELECT identificador, ancho, largo,
                       precio_por_metro_cuadrado, estado
                FROM stands
                ORDER BY identificador
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                stands.add(mapearStand(resultado));
            }

        } catch (SQLException e) {
            throw new AccesoDatosException(
                    "Error al consultar los stands.", e);
        }

        return stands;
    }

    // READ: buscar un stand por identificador
    public Optional<Stand> buscarPorId(int identificador) {

        String sql = """
                SELECT identificador, ancho, largo,
                       precio_por_metro_cuadrado, estado
                FROM stands
                WHERE identificador = ?
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, identificador);

            try (ResultSet resultado = sentencia.executeQuery()) {

                if (resultado.next()) {
                    return Optional.of(mapearStand(resultado));
                }
            }

        } catch (SQLException e) {
            throw new AccesoDatosException(
                    "Error al buscar el stand.", e);
        }

        return Optional.empty();
    }

    // UPDATE: actualizar un stand
    public void actualizar(Stand stand) {

        String sql = """
                UPDATE stands
                SET ancho = ?,
                    largo = ?,
                    precio_por_metro_cuadrado = ?,
                    estado = ?
                WHERE identificador = ?
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setDouble(1, stand.getAncho());
            sentencia.setDouble(2, stand.getLargo());
            sentencia.setDouble(3, stand.getPrecioPorMetroCuadrado());
            sentencia.setString(4, stand.getEstado().name());
            sentencia.setInt(5, stand.getIdentificador());

            int filas = sentencia.executeUpdate();

            if (filas == 0) {
                throw new EntidadNoEncontradaException(
                        "Stand", stand.getIdentificador());
            }

        } catch (SQLException e) {
            throw new AccesoDatosException(
                    "Error al actualizar el stand.", e);
        }
    }

    // DELETE: eliminar un stand
    public void eliminar(int identificador) {

        String sql = "DELETE FROM stands WHERE identificador = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, identificador);

            int filas = sentencia.executeUpdate();

            if (filas == 0) {
                throw new EntidadNoEncontradaException(
                        "Stand", identificador);
            }

        } catch (SQLException e) {
            throw new AccesoDatosException(
                    "Error al eliminar el stand. Comprueba si tiene reservaciones asociadas.",
                    e);
        }
    }

    // Convertir un registro SQL en un objeto Stand
    private Stand mapearStand(ResultSet resultado) throws SQLException {

        return new Stand(
                resultado.getInt("identificador"),
                resultado.getDouble("ancho"),
                resultado.getDouble("largo"),
                resultado.getDouble("precio_por_metro_cuadrado"),
                EstadoStand.valueOf(resultado.getString("estado"))
        );
    }
}
