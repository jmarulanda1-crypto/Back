package co.edu.cesde.utils;

import static co.edu.cesde.utils.SistemaVentasConstantes.CLIENTE;
import static co.edu.cesde.utils.SistemaVentasConstantes.PRODUCTO;
import static co.edu.cesde.utils.SistemaVentasConstantes.REGISTRAR;
import static co.edu.cesde.utils.SistemaVentasConstantes.VENTA;

@SuppressWarnings("java:S106")
public final class MenuConsola {

    private MenuConsola() {
    }

    public static void mostrarSistemaVentas() {
        System.out.println("\n===== SISTEMA DE VENTAS =====\n");
        System.out.println("1. " + REGISTRAR + PRODUCTO);
        System.out.println("2. " + REGISTRAR + CLIENTE);
        System.out.println("3. " + REGISTRAR + VENTA);
        System.out.println("4. Ver Estadísticas");
        System.out.println("5. Salir");
        System.out.println();
    }

    public static void mostrarEstadisticas() {
        System.out.println("\n===== ESTADÍSTICAS =====\n");
        System.out.println("1. Producto más vendido");
        System.out.println("2. Ventas por producto");
        System.out.println("3. Total vendido");
        System.out.println("4. Volver");
        System.out.println();
    }
}

