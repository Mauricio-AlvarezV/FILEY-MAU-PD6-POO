package filey.controlador;

import filey.basedatos.EditorialDAO;
import filey.modelo.Editorial;
import filey.excepciones.ValidacionException;
import filey.excepciones.EntidadNoEncontradaException;

import java.util.List;

public class EditorialController {

    private final EditorialDAO editorialDAO;

    public EditorialController(EditorialDAO editorialDAO) {
        if (editorialDAO == null) {
            throw new ValidacionException(
                    "El DAO de editoriales no puede ser nulo.");
        }

        this.editorialDAO = editorialDAO;
    }

    // CREATE
    public void registrarEditorial(Editorial editorial) {
        if (editorial == null) {
            throw new ValidacionException(
                    "La editorial no puede ser nula.");
        }

        editorialDAO.insertar(editorial);
    }

    // READ: listar todas
    public List<Editorial> listarEditoriales() {
        return editorialDAO.listarTodos();
    }

    // READ: buscar por identificador
    public Editorial buscarEditorial(int identificador) {
        validarIdentificador(identificador);

        return editorialDAO.buscarPorId(identificador)
                .orElseThrow(() ->
                        new EntidadNoEncontradaException(
                                "Editorial", identificador));
    }

    // UPDATE
    public void actualizarEditorial(Editorial editorial) {
        if (editorial == null) {
            throw new ValidacionException(
                    "La editorial no puede ser nula.");
        }

        editorialDAO.actualizar(editorial);
    }

    // DELETE
    public void eliminarEditorial(int identificador) {
        validarIdentificador(identificador);
        editorialDAO.eliminar(identificador);
    }

    private void validarIdentificador(int identificador) {
        if (identificador <= 0) {
            throw new ValidacionException(
                    "El identificador debe ser mayor que cero.");
        }
    }
}
