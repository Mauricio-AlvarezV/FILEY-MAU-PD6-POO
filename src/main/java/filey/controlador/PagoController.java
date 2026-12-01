package filey.controlador;

import filey.basedatos.PagoDAO;
import filey.modelo.Pago;
import filey.excepciones.EntidadNoEncontradaException;
import filey.excepciones.ValidacionException;

import java.time.YearMonth;
import java.util.List;

public class PagoController {

    private final PagoDAO pagoDAO;

    public PagoController(PagoDAO pagoDAO) {

        if (pagoDAO == null) {
            throw new ValidacionException(
                    "El DAO de pagos no puede ser nulo.");
        }

        this.pagoDAO = pagoDAO;
    }

    // CREATE
    public void registrarPago(Pago pago) {

        if (pago == null) {
            throw new ValidacionException(
                    "El pago no puede ser nulo.");
        }

        pagoDAO.insertar(pago);
    }

    // READ: listar todos
    public List<Pago> listarPagos() {
        return pagoDAO.listarTodos();
    }

    // READ: buscar por identificador
    public Pago buscarPago(int identificador) {

        if (identificador <= 0) {
            throw new ValidacionException(
                    "El identificador debe ser positivo.");
        }

        return pagoDAO.buscarPorId(identificador)
                .orElseThrow(() ->
                        new EntidadNoEncontradaException(
                                "Pago", identificador));
    }

    // READ: pagos de una reservacion
    public List<Pago> listarPagosPorReservacion(int idReservacion) {

        if (idReservacion <= 0) {
            throw new ValidacionException(
                    "El identificador de reservacion debe ser positivo.");
        }

        return pagoDAO.listarPorReservacion(idReservacion);
    }

    // READ: pagos de un mes
    public List<Pago> listarPagosPorMes(int anio, int mes) {

        try {
            YearMonth.of(anio, mes);
        } catch (RuntimeException e) {
            throw new ValidacionException(
                    "El mes o el anio no son validos.");
        }

        return pagoDAO.listarPorMes(anio, mes);
    }

    // UPDATE
    public void actualizarPago(Pago pago) {

        if (pago == null) {
            throw new ValidacionException(
                    "El pago no puede ser nulo.");
        }

        pagoDAO.actualizar(pago);
    }

    // DELETE
    public void eliminarPago(int identificador) {

        if (identificador <= 0) {
            throw new ValidacionException(
                    "El identificador debe ser positivo.");
        }

        pagoDAO.eliminar(identificador);
    }
    // READ: lista las editoriales que ya saldaron su reservacion llamando los metodos de pago DAO
public List<String> listarEditorialesConReservacionPagada() {
    return pagoDAO.listarEditorialesConReservacionPagada();
}

// READ: listar reservaciones con pagos pendientes
public List<String> listarReservacionesConPagoPendiente() {
    return pagoDAO.listarReservacionesConPagoPendiente();
}
}
