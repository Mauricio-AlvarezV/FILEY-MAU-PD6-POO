package filey.controlador;

import filey.basedatos.StandDAO;
import filey.modelo.Stand;
import filey.excepciones.ValidacionException;
import filey.excepciones.EntidadNoEncontradaException;

import java.util.List;

public class StandController {

    private final StandDAO standDAO;

    public StandController(StandDAO standDAO) {
        if (standDAO == null) {
            throw new ValidacionException("El DAO de stands no puede ser nulo.");
        }

        this.standDAO = standDAO;
    }

    // CREATE
    public void registrarStand(Stand stand) {
        if (stand == null) {
            throw new ValidacionException("El stand no puede ser nulo.");
        }

        standDAO.insertar(stand);
    }

    // READ: listar todos
    public List<Stand> listarStands() {
        return standDAO.listarTodos();
    }

    // READ: buscar por identificador
    public Stand buscarStand(int identificador) {
        validarIdentificador(identificador);

        return standDAO.buscarPorId(identificador)
                .orElseThrow(() ->
                        new EntidadNoEncontradaException("Stand", identificador));
    }

    // UPDATE
    public void actualizarStand(Stand stand) {
        if (stand == null) {
            throw new ValidacionException("El stand no puede ser nulo.");
        }

        standDAO.actualizar(stand);
    }

    // DELETE
    public void eliminarStand(int identificador) {
        validarIdentificador(identificador);
        standDAO.eliminar(identificador);
    }

    private void validarIdentificador(int identificador) {
        if (identificador <= 0) {
            throw new ValidacionException(
                    "El identificador debe ser mayor que cero.");
        }
    }
}
