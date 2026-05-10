package co.edu.cesde.models;

public class Cliente {

    private final int idCliente;
    private final String nombreCliente;

    private static int autoGeneradorId = 1;

    public Cliente(String nombreCliente) {
        if (nombreCliente == null || nombreCliente.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente no puede ser nulo o vacío");
        }
        this.idCliente = autoGeneradorId++;
        this.nombreCliente = nombreCliente;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    @Override
    public String toString() {
        return "Cliente{" + "id=" + idCliente + ", nombre=" + nombreCliente + '}';
    }

    public int getIdCliente() {
        return idCliente;
    }
}
