package tarea1;

import java.io.File;
import java.io.IOException;

public class Lanzador {

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Debes indicar al menos un fichero de entrada.");
            return;
        }

        String clase = "tarea1.ComprobadorCadena";
        int ejecuciones = 0;

        for (String ficheroEntrada : args) {
            File entrada = new File(ficheroEntrada);
            if (!entrada.exists()) {
                System.out.println("El fichero " + ficheroEntrada + " no existe.");
                continue;
            }

            String ficheroSalida = "S" + ficheroEntrada;
            String ficheroError = "E" + ficheroEntrada;

            try {
                ProcessBuilder pb = new ProcessBuilder("java", "-cp", "bin", clase, ficheroEntrada);
                pb.redirectInput(entrada);
                pb.redirectOutput(new File(ficheroSalida));
                pb.redirectError(new File(ficheroError));

                Process proceso = pb.start();
                proceso.waitFor();

                ejecuciones++;

            } catch (IOException | InterruptedException e) {
                System.out.println("Error al ejecutar la parte A: " + e.getMessage());
            }
        }

        System.out.println("Se va a probar el programa " + ejecuciones + " veces");
        System.out.println("Fin de proceso...");
    }
}
