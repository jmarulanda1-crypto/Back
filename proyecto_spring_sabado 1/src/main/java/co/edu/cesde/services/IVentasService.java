package co.edu.cesde.services;

import co.edu.cesde.models.Producto;
import co.edu.cesde.models.Venta;

import java.math.BigDecimal;
import java.util.List;

void registrarVenta(Venta venta);

public interface IVentasService {

    boolean registrarVenta(Venta venta);
    List<Venta> listarVentas();
    int ventasPorProducto(int idProducto);
    BigDecimal totalVendido();
    Producto productoMasVendido();
}

@Override
public void registrarVenta(Venta venta) {
    if (venta == null) {
        throw new IllegalArgumentException("La venta no puede ser null");
    }
    Producto producto = venta.getProducto();
    if (producto.getStock() < venta.getCantidadVendida()) {
        throw new StockInsuficienteException(producto.getStock());
    }
    producto.descontarStock(venta.getCantidadVendida());
    almacenVentas.getVentas().add(venta);
}
