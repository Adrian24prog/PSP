package EjercicioTarea2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Scanner;

public class LanzadorPrimos {

    public void lanzarPrimos() {
        Scanner teclado = new Scanner(System.in);
        int N, M;

        // Pedir N y M por consola, serán parámetros para el proceso hijo
        do {
            System.out.println("Introduce N (>=0): ");
            N = teclado.nextInt();
            System.out.println("Introduce M (<1000 y >= N): ");
            M = teclado.nextInt();
        } while (N < 0 || M >= 1000 || M < N);

        // Cerrar el scanner
        teclado.close();

        File path = new File(".\\bin"); // Ruta del directorio bin
        String clase = "EjercicioTarea2.CalcularPrimos";

        try {
            // Inicio el proceso
            ProcessBuilder pb = new ProcessBuilder("java", "-cp", path.getAbsolutePath(), clase);
            pb.redirectErrorStream(true); // Fusiono stdout y stderr
            Process proceso = pb.start();

            // Envio N y M al proceso hijo
            try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(proceso.getOutputStream()))) {
                bw.write(String.valueOf(N));
                bw.newLine();
                bw.write(String.valueOf(M));
                bw.newLine();
                bw.flush();
            }

            // Leo la salida del proceso hijo
            try (BufferedReader br = new BufferedReader(new InputStreamReader(proceso.getInputStream(), "UTF-8"))) {
                String linea;
                System.out.println("\nN: " + N);
                System.out.println("M: " + M);
                System.out.println("Primos en el rango:");
                while ((linea = br.readLine()) != null) {
                    System.out.println(linea);
                }
            }

            // Esperar a que termine el hijo
            int codigoSalida = proceso.waitFor();
            // Mostrar el código de salida del proceso hijo
            System.out.println("\nEl proceso hijo terminó con código: " + codigoSalida);

        } catch (IOException e) {
            System.err.println("Error de E/S: " + e.getMessage());
        } catch (InterruptedException e) {
            System.err.println("El proceso padre fue interrumpido mientras esperaba al hijo.");
        } catch (Exception e) {
            System.err.println("Se ha producido un error inesperado: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        LanzadorPrimos l = new LanzadorPrimos();
        l.lanzarPrimos();
    }
}