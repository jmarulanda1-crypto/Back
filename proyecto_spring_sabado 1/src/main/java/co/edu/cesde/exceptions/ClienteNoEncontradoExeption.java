package co.edu.cesde.exceptions;

public class ClienteNoEncontradoException extends RuntimeException {

    public ClienteNoEncontradoException(int id) {
        super("Cliente no encontrado con id: " + id);
    }
}
