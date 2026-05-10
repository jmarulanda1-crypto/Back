package co.edu.cesde.services;

import co.edu.cesde.models.Cliente;

import java.util.List;

public interface IClientesService {

    void registrarCliente(Cliente cliente);
    List<Cliente> listarClientes();
    Cliente getCliente(int idCliente);
}

