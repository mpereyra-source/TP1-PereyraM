package resolPereyraM;

import java.util.Scanner;

public class Ejercicio10 {
    public static void ejecutar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresá una contraseña: ");
        String pass = sc.nextLine();

        if (esSegura(pass)) {
            System.out.println("La contraseña es segura.");
        } else {
            System.out.println("La contraseña no es segura.");
        }
    }

    public static boolean esSegura(String pass) {
        if (pass.length() < 8) return false;

        int mayus = 0, minus = 0, digitos = 0;

        for (int i = 0; i < pass.length(); i++) {
            char c = pass.charAt(i);

            if (Character.isUpperCase(c)) mayus++;
            else if (Character.isLowerCase(c)) minus++;
            else if (Character.isDigit(c)) digitos++;
        }

        return mayus >= 2 && minus >= 3 && digitos >= 2;
    }
}
