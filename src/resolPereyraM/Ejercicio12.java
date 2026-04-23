package resolPereyraM;

import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio12 {
    public static void ejecutar() {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Ingresá el número " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        int[] ordenado = Arrays.copyOf(numeros, numeros.length);

        Arrays.sort(ordenado);

        System.out.println("Arreglo ordenado de mayor a menor:");
        for (int i = ordenado.length - 1; i >= 0; i--) {
            System.out.print(ordenado[i] + " ");
        }
        System.out.println();
    }
}
