package filey.basedatos;

import filey.excepciones.AccesoDatosException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private ConexionBD() {
    }

    public static Connection obtenerConexion() {
        String url = System.getenv("DB_URL");
        String usuario = System.getenv("DB_USER");
        String contrasena = System.getenv("DB_PASSWORD");

        if (url == null || usuario == null || contrasena == null
                || url.isBlank() || usuario.isBlank() || contrasena.isBlank()) {
            throw new AccesoDatosException(
                    "Faltan las variables de entorno DB_URL, DB_USER o DB_PASSWORD."
            );
        }

        try {
            return DriverManager.getConnection(url, usuario, contrasena);
        } catch (SQLException e) {
            throw new AccesoDatosException(
                    "No fue posible establecer la conexion con la base de datos.",
                    e
            );
        }
    }
}
