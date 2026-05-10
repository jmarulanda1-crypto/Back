package co.edu.cesde.app;

import co.edu.cesde.config.CreadorSistemaVentas;

public class Main {

    public static void main(String[] args) {
        SistemaVentas sistemaVentas = CreadorSistemaVentas.crear();
        sistemaVentas.run();
    }
}
