package resolPereyraM;

import java.util.Scanner;

public class Ejercicio9 {
    public static void ejecutar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresá un texto: ");
        String texto = sc.nextLine();

        int cantidad = contarPalabras(texto);
        System.out.println("Cantidad de palabras: " + cantidad);
    }

    public static int contarPalabras(String texto) {
        String[] palabras = texto.trim().split("[\\s,.;:!?]+");
        if (texto.trim().isEmpty()) {
            return 0;
        }
        return palabras.length;
    }
}
