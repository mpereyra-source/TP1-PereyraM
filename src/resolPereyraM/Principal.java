package resolPereyraM;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n===== MENU DE EJERCICIOS =====");
            System.out.println("1. Programa saludador");
            System.out.println("2. Número par");
            System.out.println("3. Tabla de multiplicar");
            System.out.println("4. Contar vocales");
            System.out.println("5. Palíndromo");
            System.out.println("6. Adivina el número");
            System.out.println("7. Menú interactivo");
            System.out.println("8. Conversor de temperatura");
            System.out.println("9. Cuenta palabras");
            System.out.println("10. Validar contraseña segura");
            System.out.println("11. Fibonacci");
            System.out.println("12. Arreglo unidimensional");
            System.out.println("13. Notas de estudiantes");
            System.out.println("14. Quitando ceros");
            System.out.println("0. Salir");
            System.out.print("Elegí una opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    Ejercicio1.ejecutar(args);
                    break;
                case 2:
                    Ejercicio2.ejecutar(args);
                    break;
                case 3:
                    Ejercicio3.ejecutar();
                    break;
                case 4:
                    Ejercicio4.ejecutar();
                    break;
                case 5:
                    Ejercicio5.ejecutar();
                    break;
                case 6:
                    Ejercicio6.ejecutar();
                    break;
                case 7:
                    Ejercicio7.ejecutar();
                    break;
                case 8:
                    Ejercicio8.ejecutar();
                    break;
                case 9:
                    Ejercicio9.ejecutar();
                    break;
                case 10:
                    Ejercicio10.ejecutar();
                    break;
                case 11:
                    Ejercicio11.ejecutar();
                    break;
                case 12:
                    Ejercicio12.ejecutar();
                    break;
                case 13:
                    Ejercicio13.ejecutar();
                    break;
                case 14:
                    Ejercicio14.ejecutar();
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 0);

        sc.close();
    }
}
