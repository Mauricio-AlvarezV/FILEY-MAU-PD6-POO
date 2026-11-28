package filey.controlador;

import filey.basedatos.ReservacionDAO;
import filey.modelo.Reservacion;
import filey.excepciones.ValidacionException;
import filey.excepciones.EntidadNoEncontradaException;

import java.util.List;

public class ReservacionController {

    private final ReservacionDAO reservacionDAO;

    public ReservacionController(ReservacionDAO reservacionDAO) {
        if (reservacionDAO == null) {
            throw new ValidacionException(
                    "El DAO de reservaciones no puede ser nulo.");
        }

        this.reservacionDAO = reservacionDAO;
    }

    // CREATE
    public void registrarReservacion(Reservacion reservacion) {
        if (reservacion == null) {
            throw new ValidacionException(
                    "La reservacion no puede ser nula.");
        }

        reservacionDAO.insertar(reservacion);
    }

    // READ: listar todas
    public List<Reservacion> listarReservaciones() {
        return reservacionDAO.listarTodos();
    }

    // READ: buscar por identificador
    public Reservacion buscarReservacion(int identificador) {
        validarIdentificador(identificador);

        return reservacionDAO.buscarPorId(identificador)
                .orElseThrow(() ->
                        new EntidadNoEncontradaException(
                                "Reservacion", identificador));
    }

    // UPDATE
    public void actualizarReservacion(Reservacion reservacion) {
        if (reservacion == null) {
            throw new ValidacionException(
                    "La reservacion no puede ser nula.");
        }

        reservacionDAO.actualizar(reservacion);
    }

    // DELETE
    public void eliminarReservacion(int identificador) {
        validarIdentificador(identificador);
        reservacionDAO.eliminar(identificador);
    }

    private void validarIdentificador(int identificador) {
        if (identificador <= 0) {
            throw new ValidacionException(
                    "El identificador debe ser mayor que cero.");
        }
    }
}
