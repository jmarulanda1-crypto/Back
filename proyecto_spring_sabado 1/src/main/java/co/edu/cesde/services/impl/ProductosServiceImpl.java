package co.edu.cesde.services.impl;

import co.edu.cesde.models.Producto;
import co.edu.cesde.services.IProductosService;

import java.util.List;

public class ProductosServiceImpl implements IProductosService {

    private final AlmacenVentas almacenVentas;


    public ProductosServiceImpl(AlmacenVentas almacenVentas) {


        this.almacenVentas = almacenVentas;
    }

    @Override
    public void registrarProducto(Producto producto) {
        if (producto==null) {
            throw new IllegalArgumentException("El cliente no puede ser nulo");
        }
        almacenVentas.getProductos().add(producto);

        if (producto.getIdProducto() <= 0) {
            throw new IllegalArgumentException("El ID del producto debe ser un número positivo");
        }
        almacenVentas.getProductos().add(producto);
    }


    @Override
    public List<Producto> listarProductos() {
        return almacenVentas.getProductos();
    }

    @Override
    public Producto getProducto(int idProducto) {
        for (Producto producto : almacenVentas.getProductos()) {
            if (producto.getIdProducto() == idProducto) {
                return producto;
            }
        }
        return null;
    }
}

@Override
public Producto getProducto(int idProducto) {
    for (Producto producto : almacenVentas.getProductos()) {
        if (producto.getIdProducto() == idProducto) {
            return producto;
        }
    }
    throw new ProductoNoEncontradoException(idProducto);
}



