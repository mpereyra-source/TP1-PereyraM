package resolPereyraM;

import java.util.ArrayList;

public class Ejercicio14 {
    public static void ejecutar() {
        int[][] matriz = {
            {1, 2, 0, 3, 0, 7},
            {0, 0, 0, 0},
            {0, 6, 9, 8, 0, 9, 6},
            {0, 0, 0, 0, 7, 9, 0, 0},
            {0, 0, 0, 0, 0},
            {8, 7, 0, 8, 9, 0, 8}
        };

        System.out.println("Matriz original:");
        mostrar(matriz);

        int[][] resultado = quitarCeros(matriz);

        System.out.println("\nMatriz sin ceros:");
        mostrar(resultado);
    }

    public static int[][] quitarCeros(int[][] matriz) {
        ArrayList<int[]> filas = new ArrayList<>();

        for (int i = 0; i < matriz.length; i++) {
            ArrayList<Integer> elementos = new ArrayList<>();

            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] != 0) {
                    elementos.add(matriz[i][j]);
                }
            }

            if (!elementos.isEmpty()) {
                int[] nuevaFila = new int[elementos.size()];
                for (int k = 0; k < elementos.size(); k++) {
                    nuevaFila[k] = elementos.get(k);
                }
                filas.add(nuevaFila);
            }
        }

        int[][] resultado = new int[filas.size()][];
        for (int i = 0; i < filas.size(); i++) {
            resultado[i] = filas.get(i);
        }

        return resultado;
    }

    public static void mostrar(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
}
