package resolPereyraM;

import java.util.Random;
import java.util.Scanner;

public class Ejercicio6 {
    public static void ejecutar() {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int numeroSecreto = rand.nextInt(100) + 1;
        int intento;

        System.out.println("Adiviná el número entre 1 y 100.");

        do {
            System.out.print("Tu intento: ");
            intento = sc.nextInt();

            if (intento < numeroSecreto) {
                System.out.println("Más alto.");
            } else if (intento > numeroSecreto) {
                System.out.println("Más bajo.");
            } else {
                System.out.println("¡Correcto! Adivinaste el número.");
            }
        } while (intento != numeroSecreto);
    }
}
