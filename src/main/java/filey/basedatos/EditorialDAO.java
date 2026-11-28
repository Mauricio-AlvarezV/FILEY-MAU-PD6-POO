package filey.basedatos;

import filey.modelo.Editorial;
import filey.excepciones.AccesoDatosException;
import filey.excepciones.EntidadNoEncontradaException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EditorialDAO {

    // CREATE
    public void insertar(Editorial editorial) {

        String sql = """
                INSERT INTO editoriales
                (identificador, nombre, correo)
                VALUES (?, ?, ?)
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, editorial.getIdentificador());
            sentencia.setString(2, editorial.getNombre());
            sentencia.setString(3, editorial.getCorreo());

            sentencia.executeUpdate();

        } catch (SQLException e) {
            throw new AccesoDatosException(
                    "Error al insertar la editorial.", e);
        }
    }

    // READ: listar todas
    public List<Editorial> listarTodos() {

        List<Editorial> editoriales = new ArrayList<>();

        String sql = """
                SELECT identificador, nombre, correo
                FROM editoriales
                ORDER BY identificador
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                editoriales.add(mapearEditorial(resultado));
            }

        } catch (SQLException e) {
            throw new AccesoDatosException(
                    "Error al consultar las editoriales.", e);
        }

        return editoriales;
    }

    // READ: buscar por identificador
    public Optional<Editorial> buscarPorId(int identificador) {

        String sql = """
                SELECT identificador, nombre, correo
                FROM editoriales
                WHERE identificador = ?
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, identificador);

            try (ResultSet resultado = sentencia.executeQuery()) {

                if (resultado.next()) {
                    return Optional.of(mapearEditorial(resultado));
                }
            }

        } catch (SQLException e) {
            throw new AccesoDatosException(
                    "Error al buscar la editorial.", e);
        }

        return Optional.empty();
    }

    // UPDATE
    public void actualizar(Editorial editorial) {

        String sql = """
                UPDATE editoriales
                SET nombre = ?, correo = ?
                WHERE identificador = ?
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, editorial.getNombre());
            sentencia.setString(2, editorial.getCorreo());
            sentencia.setInt(3, editorial.getIdentificador());

            int filas = sentencia.executeUpdate();

            if (filas == 0) {
                throw new EntidadNoEncontradaException(
                        "Editorial", editorial.getIdentificador());
            }

        } catch (SQLException e) {
            throw new AccesoDatosException(
                    "Error al actualizar la editorial.", e);
        }
    }

    // DELETE
    public void eliminar(int identificador) {

        String sql = """
                DELETE FROM editoriales
                WHERE identificador = ?
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, identificador);

            int filas = sentencia.executeUpdate();

            if (filas == 0) {
                throw new EntidadNoEncontradaException(
                        "Editorial", identificador);
            }

        } catch (SQLException e) {
            throw new AccesoDatosException(
                    "Error al eliminar la editorial. Comprueba si tiene reservaciones asociadas.",
                    e);
        }
    }

    // Mapear resultado SQL a Editorial
    private Editorial mapearEditorial(ResultSet resultado)
            throws SQLException {

        return new Editorial(
                resultado.getInt("identificador"),
                resultado.getString("nombre"),
                resultado.getString("correo")
        );
    }
}
