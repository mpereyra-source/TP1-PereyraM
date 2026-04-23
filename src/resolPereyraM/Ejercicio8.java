package resolPereyraM;

import java.util.Scanner;

public class Ejercicio8 {
    public static void ejecutar() {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Celsius a Fahrenheit");
        System.out.println("2. Fahrenheit a Celsius");
        System.out.print("Elegí una opción: ");
        int opcion = sc.nextInt();

        System.out.print("Ingresá la temperatura: ");
        double temp = sc.nextDouble();

        switch (opcion) {
            case 1:
                double f = (temp * 9 / 5) + 32;
                System.out.println("Resultado: " + f + " °F");
                break;
            case 2:
                double c = (temp - 32) * 5 / 9;
                System.out.println("Resultado: " + c + " °C");
                break;
            default:
                System.out.println("Opción inválida.");
        }
    }
}
