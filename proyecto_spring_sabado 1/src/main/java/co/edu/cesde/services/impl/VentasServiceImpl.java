package co.edu.cesde.services.impl;

import co.edu.cesde.models.Producto;
import co.edu.cesde.models.Venta;
import co.edu.cesde.services.IVentasService;

import java.math.BigDecimal;
import java.util.List;

void registrarVenta(Venta venta);


public class VentasServiceImpl implements IVentasService {

    private final AlmacenVentas almacenVentas;


    public VentasServiceImpl(AlmacenVentas almacenVentas) {
        this.almacenVentas = almacenVentas;
    }

    @Override
    public boolean registrarVenta(Venta venta) {
        Producto producto = venta.getProducto();

        if (producto.getStock() < venta.getCantidadVendida()) {
            return false;
        }

        producto.descontarStock(venta.getCantidadVendida());
        almacenVentas.getVentas().add(venta);
        return true;
    }

    @Override
    public List<Venta> listarVentas() {
        return almacenVentas.getVentas();
    }

    @Override
    public int ventasPorProducto(int idProducto) {
        int cantidadVendida = 0;
        for (Venta venta : almacenVentas.getVentas()) {
            if (venta.getProducto().getIdProducto() == idProducto) {
                cantidadVendida += venta.getCantidadVendida();
            }
        }
        return cantidadVendida;
    }

    @Override
    public BigDecimal totalVendido() {
        BigDecimal total = BigDecimal.ZERO;
        for (Venta venta : almacenVentas.getVentas()) {
            BigDecimal subtotal = venta.getProducto().getPrecioProducto()
                    .multiply(BigDecimal.valueOf(venta.getCantidadVendida()));
            total = total.add(subtotal);
        }
        return total;
    }

    @Override
    public Producto productoMasVendido() {
        if (almacenVentas.getVentas().isEmpty()) {
            return null;
        }

        Producto productoMasVendido = null;
        int mayorCantidadVendida = -1;

        for (Venta ventaActual : almacenVentas.getVentas()) {
            int idProductoActual = ventaActual.getProducto().getIdProducto();
            int cantidadTotalProducto = 0;

            for (Venta venta : almacenVentas.getVentas()) {
                if (venta.getProducto().getIdProducto() == idProductoActual) {
                    cantidadTotalProducto += venta.getCantidadVendida();
                }
            }

            if (cantidadTotalProducto > mayorCantidadVendida) {
                mayorCantidadVendida = cantidadTotalProducto;
                productoMasVendido = ventaActual.getProducto();
            }
        }

        return productoMasVendido;
    }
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


