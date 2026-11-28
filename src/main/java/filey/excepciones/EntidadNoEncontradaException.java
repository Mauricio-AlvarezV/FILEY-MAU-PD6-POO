package filey.excepciones;

public class EntidadNoEncontradaException extends RuntimeException {

    public EntidadNoEncontradaException(String entidad, Object id) {
        super("No se encontro la entidad " + entidad + " con identificador: " + id);
    }
}
