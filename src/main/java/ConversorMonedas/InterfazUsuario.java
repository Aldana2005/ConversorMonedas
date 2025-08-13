package ConversorMonedas;

import java.util.Scanner;

public class InterfazUsuario {

    public static void mostrarMenu() {
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n🌟 Sea bienvenido/a al Conversor de Moneda 🌟");
            System.out.println("Seleccione una opción:");
            System.out.println("1 - USD a BRL (Real brasileño)");
            System.out.println("2 - USD a EUR (Euro)");
            System.out.println("3 - USD a ARS (Peso argentino)");
            System.out.println("4 - USD a COP (Peso colombiano)");
            System.out.println("5 - USD a CLP (Peso chileno)");
            System.out.println("6 - Salir");
            System.out.print("Elija una opción válida: ");

            if (!scanner.hasNextInt()) {
                System.out.println("❌ Entrada inválida. Debe ingresar un número.");
                scanner.next(); // limpiar entrada
                continue;
            }

            int opcion = scanner.nextInt();

            if (opcion == 6) {
                System.out.println("👋 Gracias por usar el conversor. ¡Hasta pronto!");
                continuar = false;
                break;
            }

            System.out.print("Ingrese el monto en USD: ");
            if (!scanner.hasNextDouble()) {
                System.out.println("❌ Entrada inválida. Debe ingresar un número decimal.");
                scanner.next(); // limpiar entrada
                continue;
            }

            double monto = scanner.nextDouble();

            if (monto <= 0) {
                System.out.println("❌ El monto debe ser mayor que cero.");
                continue;
            }

            switch (opcion) {
                case 1 -> Conversor.convertirMoneda("USD", "BRL", monto);
                case 2 -> Conversor.convertirMoneda("USD", "EUR", monto);
                case 3 -> Conversor.convertirMoneda("USD", "ARS", monto);
                case 4 -> Conversor.convertirMoneda("USD", "COP", monto);
                case 5 -> Conversor.convertirMoneda("USD", "CLP", monto);
                default -> System.out.println("❌ Opción inválida. Intente nuevamente.");
            }
        }

        scanner.close();
    }
}