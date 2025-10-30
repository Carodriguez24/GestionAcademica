package com.tuempresa.gestion.util;

import java.util.Scanner;

public class PedirDatos {
    private static final Scanner sc = new Scanner(System.in);

    public static String pedirString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    public static int pedirInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String line = sc.nextLine().trim();
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor ingrese un número entero.");
            }
        }
    }

    public static String pedirTexto(String s) {
        String o = null;
        return o;
    }

    public static double pedirDouble(String s) {
        return 0;
    }
}
