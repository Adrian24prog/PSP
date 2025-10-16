package tarea1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ComprobadorCadena {

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("No se ha proporcionado fichero de entrada.");
            return;
        }

        File ficheroEntrada = new File(args[0]);
        if (!ficheroEntrada.exists()) {
            System.out.println("El fichero " + args[0] + " no existe.");
            return;
        }

        try (Scanner teclado = new Scanner(ficheroEntrada)) {
            String nombre;
            String nombreMayor = "";
            String nombreMenor = "";
            int edad = 0, cont = 0;
            int edadMayor = Integer.MIN_VALUE;
            int edadMenor = Integer.MAX_VALUE;

            while (teclado.hasNextLine()) {
                nombre = teclado.nextLine().trim();
                if (nombre.equals("*")) break;
                if (nombre.isBlank()) continue;

                if (!teclado.hasNextLine()) break;
                String entradaEdad = teclado.nextLine().trim();
                try {
                    edad = Integer.parseInt(entradaEdad);
                    if (edad < 1 || edad > 99) continue;
                } catch (NumberFormatException nfe) {
                    continue;
                }

                cont++;
                if (edad > edadMayor) {
                    edadMayor = edad;
                    nombreMayor = nombre;
                }
                if (edad < edadMenor) {
                    edadMenor = edad;
                    nombreMenor = nombre;
                }
            }

            System.out.println("Número de alumnos leídos: " + cont);
            if (cont > 0) {
                System.out.println("Alumno con mayor edad: " + nombreMayor + " (" + edadMayor + " años)");
                System.out.println("Alumno con menor edad: " + nombreMenor + " (" + edadMenor + " años)");
            } else {
                System.out.println("No se introdujeron alumnos válidos.");
            }

        } catch (FileNotFoundException e) {
            System.out.println("Error al abrir el fichero: " + e.getMessage());
        }
    }
}
