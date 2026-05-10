package co.edu.cesde.services.impl;

import co.edu.cesde.models.Cliente;
import co.edu.cesde.models.Producto;
import co.edu.cesde.models.Venta;

import java.util.ArrayList;
import java.util.List;

public class AlmacenVentas {

    private final List<Producto> productos = new ArrayList<>();
    private final List<Cliente> clientes = new ArrayList<>();
    private final List<Venta> ventas = new ArrayList<>();

    public List<Producto> getProductos() {
        return productos;
    }

    public List<Cliente> getClientes() {
        return clientes;
    }

    public List<Venta> getVentas() {
        return ventas;
    }
}


