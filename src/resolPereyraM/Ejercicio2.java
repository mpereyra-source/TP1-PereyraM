package resolPereyraM;

public class Ejercicio2 {
    public static void ejecutar(String[] args) {
        if (args.length > 0) {
            int num = Integer.parseInt(args[0]);
            if (num % 2 == 0) {
                System.out.println("El número " + num + " es par.");
            } else {
                System.out.println("El número " + num + " no es par.");
            }
        } else {
            System.out.println("No se recibió un número por línea de comandos.");
        }
    }
}
