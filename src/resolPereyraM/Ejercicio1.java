package resolPereyraM;

public class Ejercicio1 {
    public static void ejecutar(String[] args) {
        if (args.length > 0) {
            System.out.println("¡Hola " + args[0] + "!");
        } else {
            System.out.println("No se recibió el nombre por línea de comandos.");
        }
    }
}