package co.edu.cesde.exceptions;

public class StockInsuficienteException extends RuntimeException {

    public StockInsuficienteException(int disponible) {
        super("Stock insuficiente. Disponible: " + disponible);
    }
}
