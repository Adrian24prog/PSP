package ejercicioExamen;

import java.io.*;
import java.util.ArrayList;

public class LanzadorNumeros {

    public static void main(String[] args) throws InterruptedException {

        String clase1 = "ejercicioExamen.ComprobadorMultiplos5";
        String clase2 = "ejercicioExamen.ImprimidorSiNo";

        ArrayList<Integer> numeros = new ArrayList<>();
        numeros.add(3);
        numeros.add(7);
        numeros.add(5);

        try {
            for (int numero : numeros) {

                // === PROCESO 1 ===
                ProcessBuilder pb1 = new ProcessBuilder("java", "-cp", "bin", clase1);
                pb1.redirectErrorStream(true);
                Process p1 = pb1.start();

                // Enviar número
                try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(p1.getOutputStream()))) {
                    bw.write(String.valueOf(numero));
                    bw.newLine();
                    bw.flush();
                }

                // Leer respuesta
                String respuesta;
                try (BufferedReader br = new BufferedReader(new InputStreamReader(p1.getInputStream()))) {
                    respuesta = br.readLine();
                    System.out.println(numero + " → resultado del Comprobador: " + respuesta);
                }

                p1.waitFor();

                // === PROCESO 2 ===
                ProcessBuilder pb2 = new ProcessBuilder("java", "-cp", "bin", clase2);
                pb2.redirectErrorStream(true);
                Process p2 = pb2.start();

                // Enviar la respuesta al segundo proceso
                try (BufferedWriter bw2 = new BufferedWriter(new OutputStreamWriter(p2.getOutputStream()))) {
                    bw2.write(respuesta);
                    bw2.newLine();
                    bw2.flush();
                }

                // Leer salida del segundo proceso
                try (BufferedReader br2 = new BufferedReader(new InputStreamReader(p2.getInputStream()))) {
                    String linea2;
                    while ((linea2 = br2.readLine()) != null) {
                        System.out.println(" → " + linea2);
                    }
                }

                p2.waitFor();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

