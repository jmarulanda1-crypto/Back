package co.edu.cesde.exceptions;

public class ProductoNoEncontradoException extends RuntimeException {

    public ProductoNoEncontradoException(int id) {
        super("Producto no encontrado con id: " + id);
    }
}