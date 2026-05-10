package co.edu.cesde.services.impl;

import co.edu.cesde.models.Cliente;
import co.edu.cesde.services.IClientesService;

import java.util.List;

public class ClientesServiceImpl implements IClientesService {

    private final AlmacenVentas almacenVentas;


    public ClientesServiceImpl(AlmacenVentas almacenVentas) {
        this.almacenVentas = almacenVentas;
    }

    @Override
    public void registrarCliente(Cliente cliente) {
        if (cliente==null) {
            throw new IllegalArgumentException("El cliente no puede ser nulo");
        }
        almacenVentas.getClientes().add(cliente);

        if (cliente.getIdCliente() <= 0) {
            throw new IllegalArgumentException("El ID del cliente debe ser un número positivo");
        }
    }

    @Override
    public List<Cliente> listarClientes() {
        return almacenVentas.getClientes();
    }

    @Override
    public Cliente getCliente(int idCliente) {
        for (Cliente cliente : almacenVentas.getClientes()) {
            if (cliente.getIdCliente() == idCliente) {
                return cliente;
            }
        }
        return null;
    }
}
@Override
public Cliente getCliente(int idCliente) {
    for (Cliente cliente : almacenVentas.getClientes()) {
        if (cliente.getIdCliente() == idCliente) {
            return cliente;
        }
    }
    throw new ClienteNoEncontradoException(idCliente);
}

