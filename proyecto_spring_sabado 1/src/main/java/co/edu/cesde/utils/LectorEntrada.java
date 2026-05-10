package co.edu.cesde.utils;

import java.math.BigDecimal;
import java.util.Scanner;

@SuppressWarnings("java:S106")
public class LectorEntrada {

    private static final String PATRON_DECIMAL = "\\d+(\\.\\d+)?";

    private final Scanner scanner;

    public LectorEntrada() {
        this.scanner = new Scanner(System.in);
    }

    public int leerEntero(String mensaje) {
        System.out.println(mensaje);
        while (!scanner.hasNextInt()) {
            System.out.println("Por favor, ingrese una opción válida.");
            scanner.nextLine();
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }

    public BigDecimal leerDecimal(String mensaje) {
        System.out.println(mensaje);
        while (true) {
            String texto = scanner.nextLine().trim().replace(",", ".");
            if (texto.matches(PATRON_DECIMAL)) {
                BigDecimal valor = new BigDecimal(texto);
                if (valor.compareTo(BigDecimal.ZERO) > 0) {
                    return valor;
                }

                System.out.println("Por favor, ingrese un valor mayor que cero.");
            } else {
                System.out.println("Por favor, ingrese un valor numérico válido.");
            }
        }
    }

    public String leerTexto(String mensaje) {
        System.out.println(mensaje);
        while (true) {
            String texto = scanner.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("Por favor, ingrese un texto válido.");
        }
    }
}


