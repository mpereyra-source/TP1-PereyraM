package resolPereyraM;

public class Ejercicio13 {
    public static void ejecutar() {
        String[] estudiantes = {"Ana", "Luis", "María"};

        double[][] notas = {
            {8.0, 7.5, 9.0},
            {6.0, 7.0, 8.0},
            {9.5, 8.5, 10.0}
        };

        for (int i = 0; i < estudiantes.length; i++) {
            double suma = 0;
            for (int j = 0; j < notas[i].length; j++) {
                suma += notas[i][j];
            }
            double promedio = suma / notas[i].length;
            System.out.println(estudiantes[i] + " - Promedio: " + promedio);
        }
    }
}
