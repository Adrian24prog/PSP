package tarea1;

import java.io.*;

public class Lanzador {
    public static void main(String[] args) {
        String clase = "tarea1.Aleatorios";
        String clase2 = "tarea1.OrdenarNumeros";

        try {
            ProcessBuilder pb = new ProcessBuilder("java", "-cp", "bin", clase);
            ProcessBuilder pb2 = new ProcessBuilder("java", "-cp", "bin", clase2);

            Process procesoAleatorios = pb.start();
            Process procesoOrdenar = pb2.start();

            // Leer salida de Aleatorios y escribir en entrada de OrdenarNumeros
            try (
                BufferedReader br = new BufferedReader(new InputStreamReader(procesoAleatorios.getInputStream()));
                BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(procesoOrdenar.getOutputStream()))
            ) {
                String linea;
                while ((linea = br.readLine()) != null) {
                    bw.write(linea);
                    bw.newLine();
                }
                bw.flush();
                bw.close(); // cerrar para que OrdenarNumeros empiece a leer
            }

            procesoAleatorios.waitFor(); // esperar a que termine

            // Mostrar salida de OrdenarNumeros
            try (BufferedReader salidaOrdenada = new BufferedReader(new InputStreamReader(procesoOrdenar.getInputStream()))) {
                String linea;
                while ((linea = salidaOrdenada.readLine()) != null) {
                    System.out.println(linea);
                }
            }

            procesoOrdenar.waitFor();

        } catch (IOException | InterruptedException e) {
            System.out.println("Error ejecutando procesos: " + e.getMessage());
        }
    }
}