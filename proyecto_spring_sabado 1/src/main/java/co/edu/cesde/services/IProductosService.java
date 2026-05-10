package co.edu.cesde.services;

import co.edu.cesde.models.Producto;

import java.util.List;

public interface IProductosService {

    void registrarProducto(Producto producto);
    List<Producto> listarProductos();
    Producto getProducto(int idProducto);
}

