package resolPereyraM;

import java.util.Scanner;

public class Ejercicio7 {
    public static void ejecutar() {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- Menú interactivo ---");
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Salir");
            System.out.print("Elegí una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Primer número: ");
                    int a = sc.nextInt();
                    System.out.print("Segundo número: ");
                    int b = sc.nextInt();
                    System.out.println("Resultado: " + (a + b));
                    break;
                case 2:
                    System.out.print("Primer número: ");
                    int x = sc.nextInt();
                    System.out.print("Segundo número: ");
                    int y = sc.nextInt();
                    System.out.println("Resultado: " + (x - y));
                    break;
                case 3:
                    System.out.println("Saliendo del menú interactivo.");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 3);
    }
}
