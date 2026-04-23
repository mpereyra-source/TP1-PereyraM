package resolPereyraM;

import java.util.Scanner;

public class Ejercicio5 {
    public static void ejecutar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresá una palabra: ");
        String palabra = sc.nextLine().toLowerCase();

        String invertida = "";
        for (int i = palabra.length() - 1; i >= 0; i--) {
            invertida += palabra.charAt(i);
        }

        if (palabra.equals(invertida)) {
            System.out.println("Es palíndroma.");
        } else {
            System.out.println("No es palíndroma.");
        }
    }
}
