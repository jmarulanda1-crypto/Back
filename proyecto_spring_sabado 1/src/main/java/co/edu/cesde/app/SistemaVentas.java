package co.edu.cesde.app;

import co.edu.cesde.models.Cliente;
import co.edu.cesde.models.Producto;
import co.edu.cesde.models.Venta;
import co.edu.cesde.services.IClientesService;
import co.edu.cesde.services.IProductosService;
import co.edu.cesde.services.IVentasService;
import co.edu.cesde.utils.LectorEntrada;
import co.edu.cesde.utils.MenuConsola;

import java.math.BigDecimal;

import static co.edu.cesde.utils.SistemaVentasConstantes.CLIENTE;
import static co.edu.cesde.utils.SistemaVentasConstantes.INGRESAR_ID;
import static co.edu.cesde.utils.SistemaVentasConstantes.MENSAJE_INGRESAR_CANTIDAD;
import static co.edu.cesde.utils.SistemaVentasConstantes.MENSAJE_INGRESAR_CLIENTE;
import static co.edu.cesde.utils.SistemaVentasConstantes.MENSAJE_INGRESAR_NOMBRE_PRODUCTO;
import static co.edu.cesde.utils.SistemaVentasConstantes.MENSAJE_INGRESAR_PRECIO;
import static co.edu.cesde.utils.SistemaVentasConstantes.NO_ENCONTRADO_ID;
import static co.edu.cesde.utils.SistemaVentasConstantes.OPCION_NO_VALIDA;
import static co.edu.cesde.utils.SistemaVentasConstantes.PRODUCTO;
import static co.edu.cesde.utils.SistemaVentasConstantes.REGISTRAR;
import static co.edu.cesde.utils.SistemaVentasConstantes.SELECCION_OPCION;
import static co.edu.cesde.utils.SistemaVentasConstantes.VENTA;

@SuppressWarnings("java:S106")
public class SistemaVentas {

    private final IClientesService clientes;
    private final IProductosService productos;
    private final IVentasService ventas;
    private final LectorEntrada lectorEntrada;

    public SistemaVentas(IClientesService clientes, IProductosService productos,
                         IVentasService ventas, LectorEntrada lectorEntrada) {
        this.clientes = clientes;
        this.productos = productos;
        this.ventas = ventas;
        this.lectorEntrada = lectorEntrada;
    }

    public void run() {
        int opcion;

        do {
            MenuConsola.mostrarSistemaVentas();
            opcion = lectorEntrada.leerEntero(SELECCION_OPCION);

            switch (opcion) {
                case 1:

                    System.out.println(REGISTRAR + PRODUCTO);

                    registrarProducto();

                    listarProductos();
                    break;
                case 2:

                    System.out.println(REGISTRAR + CLIENTE);

                    registrarCliente();

                    listarClientes();
                    break;
                case 3:

                    System.out.println(REGISTRAR + VENTA);

                    registrarVenta();

                    listarVentas();
                    break;
                case 4:
                    int opcionEstadisticas;
                    do {
                        MenuConsola.mostrarEstadisticas();
                        opcionEstadisticas = lectorEntrada.leerEntero(SELECCION_OPCION);
                        runEstadisticas(opcionEstadisticas);
                    } while (opcionEstadisticas != 4);
                    break;
                case 5:

                    System.out.println("\nSaliendo del sistema...");
                    break;
                default:

                    System.out.println(OPCION_NO_VALIDA + " Por favor, " + SELECCION_OPCION + " del menú.");
            }
        } while (opcion != 5);
    }

    private void runEstadisticas(int opcion) {
        switch (opcion) {
            case 1:
                productoMasVendido();
                break;
            case 2:
                ventasPorProducto();
                break;
            case 3:
                totalVendido();
                break;
            case 4:
                break;
            default:
                System.out.println(OPCION_NO_VALIDA + " Por favor, " + SELECCION_OPCION + " del menú de estadísticas.");
        }
    }

    private void productoMasVendido() {
        Producto producto = ventas.productoMasVendido();
        if (producto == null) {
            System.out.println("No hay ventas registradas.");
            return;
        }
        int cantidad = ventas.ventasPorProducto(producto.getIdProducto());
        System.out.println("Producto más vendido: " + producto.getNombreProducto()
                + " - Cantidad vendida: " + cantidad);
    }

    private void ventasPorProducto() {
        int idProducto = lectorEntrada.leerEntero(INGRESAR_ID + "producto: ");
        Producto producto = productos.getProducto(idProducto);

        if (producto == null) {
            System.out.println(PRODUCTO + NO_ENCONTRADO_ID + idProducto);
            return;
        }

        int cantidad = ventas.ventasPorProducto(idProducto);
        BigDecimal totalVendido = producto.getPrecioProducto().multiply(BigDecimal.valueOf(cantidad));
        System.out.println("Ventas por producto: " + producto.getNombreProducto()
                + " - Cantidad vendida: " + cantidad
                + " - Total vendido: " + totalVendido);
    }

    private void registrarProducto() {
        String nombreProducto = lectorEntrada.leerTexto(MENSAJE_INGRESAR_NOMBRE_PRODUCTO);
        BigDecimal valorProducto = lectorEntrada.leerDecimal(MENSAJE_INGRESAR_PRECIO);
        int cantidadProducto = lectorEntrada.leerEntero(MENSAJE_INGRESAR_CANTIDAD);

        try {
            Producto producto = new Producto(nombreProducto, valorProducto, cantidadProducto);
            productos.registrarProducto(producto);
            System.out.println("Producto registrado exitosamente: " + producto.getNombreProducto()
                    + " - Precio: " + producto.getPrecioProducto());
        } catch (IllegalArgumentException e) {
            System.out.println("Error al registrar producto: " + e.getMessage());}
    }

    private void totalVendido() {
        BigDecimal total = ventas.totalVendido();
        System.out.println("Total vendido: " + total);
    }

    private void listarProductos() {
        for (Producto producto : productos.listarProductos()) {
            System.out.println("id: " + producto.getIdProducto()
                    + " - Producto: " + producto.getNombreProducto()
                    + " - Precio: " + producto.getPrecioProducto()
                    + " - Stock: " + producto.getStock());
        }
    }

    private void registrarCliente() {
        String nombreCliente = lectorEntrada.leerTexto(MENSAJE_INGRESAR_CLIENTE);
        try {
              Cliente cliente = new Cliente(nombreCliente);
              clientes.registrarCliente(cliente);
              System.out.println("Cliente registrado correctamente: " + cliente.getNombreCliente());
    }
        catch (IllegalArgumentException e) {
            System.out.println("Error al registrar cliente" + e.getMessage());
        }
        catch (NullPointerException e) {
            System.out.println("Error al registrar cliente" + e.getMessage());
        }
    }

    private void listarClientes() {
        for (Cliente cliente : clientes.listarClientes()) {
            System.out.println("id: " + cliente.getIdCliente()
                    + " - Cliente: " + cliente.getNombreCliente());
        }
    }

    private void registrarVenta() {
        int idCliente = lectorEntrada.leerEntero(INGRESAR_ID + CLIENTE + ": ");
        int idProducto = lectorEntrada.leerEntero(INGRESAR_ID + PRODUCTO + ": ");
        int cantidadVendida = lectorEntrada.leerEntero(MENSAJE_INGRESAR_CANTIDAD);

        Producto producto = productos.getProducto(idProducto);
        Cliente cliente = clientes.getCliente(idCliente);

        if (cliente == null) {
            System.out.println(CLIENTE + NO_ENCONTRADO_ID + idCliente);
            return;
        }
        if (producto == null) {
            System.out.println(PRODUCTO + NO_ENCONTRADO_ID + idProducto);
            return;
        }

        boolean registrada = ventas.registrarVenta(new Venta(cliente, producto, cantidadVendida));
        if (registrada) {
            System.out.println("Venta registrada correctamente.");
        } else {
            System.out.println("Stock insuficiente. Disponible: " + producto.getStock());
        }
    }

    private void listarVentas() {
        for (Venta venta : ventas.listarVentas()) {
            System.out.println(venta);
        }
    }

}
private void registrarVenta() {
    // ...validaciones de lista vacía y cantidades...
    try {
        Cliente cliente = clientes.getCliente(idCliente);
        Producto producto = productos.getProducto(idProducto);
        ventas.registrarVenta(new Venta(cliente, producto, cantidadVendida));
        System.out.println("Venta registrada correctamente.");
    } catch (ClienteNoEncontradoException | ProductoNoEncontradoException | StockInsuficienteException e) {
        System.out.println(e.getMessage());
    }
}

