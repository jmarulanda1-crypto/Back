package co.edu.cesde.models;

public class Venta {

    private final int idVenta;
    private final Cliente cliente;
    private final Producto producto;
    private final int cantidadVendida;

    private static int autoGeneradorId = 1;

    public Venta(Cliente cliente, Producto producto, int cantidadVendida) {
        this.idVenta = autoGeneradorId++;
        this.cliente = cliente;
        this.producto = producto;
        this.cantidadVendida = cantidadVendida;
    }

    public Producto getProducto() {
        return producto;
    }

    @Override
    public String toString() {
        return "Venta{" +
                "id=" + idVenta +
                ", cliente=" + cliente.getNombreCliente() +
                ", producto=" + producto.getNombreProducto() +
                ", cantidadVendida=" + cantidadVendida +
                '}';
    }

    public int getCantidadVendida() {
        return cantidadVendida;
    }
}
