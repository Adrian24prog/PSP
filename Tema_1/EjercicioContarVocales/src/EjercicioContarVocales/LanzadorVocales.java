package EjercicioContarVocales;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Scanner;

public class LanzadorVocales {

    public void lanzarContador(String archivoEntrada, String archivoSalida) {
        // Clase a ejecutar
        String clase = "EjercicioContarVocales.ContadorVocales";
        // Directorio actual
        File path = new File(".");//    "./bin" supuestame t hay que utilizar esa
        // Constructor del proceso
        ProcessBuilder pb;

        try {
            // Validar que el archivo de entrada existe
            File entrada = new File(archivoEntrada);
            if (!entrada.exists()) {
                throw new IOException("El archivo de entrada no existe");
            }

            // Crear el proceso hijo
            pb = new ProcessBuilder("java", "-cp", "bin", clase, archivoEntrada, archivoSalida).directory(path);
            // Redirigir errores a un archivo.
            pb.redirectError(new File("errorVocales.txt"));

            // Iniciar el proceso
            Process proceso = pb.start();

            // Pedir vocal al usuario
            Scanner teclado = new Scanner(System.in);
            String vocal = "";
            do {
                System.out.print("Introduce una vocal (a, e, i, o, u): ");
                vocal = teclado.nextLine().trim();
            } while (!vocal.matches("[aeiouAEIOUáéíóúÁÉÍÓÚ]") || vocal.length() != 1);
            // Cerrar el scanner
            teclado.close();

            // Enviar la vocal al proceso hijo
            try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(proceso.getOutputStream()))) {
                bw.write(vocal);
                bw.newLine();
                bw.flush();
            }

            // Esperar a que el hijo termine
            proceso.waitFor();

            // Leer la salida del proceso hijo
            try (BufferedReader brHijo = new BufferedReader(new InputStreamReader(proceso.getInputStream()))) {
                String linea;
                while ((linea = brHijo.readLine()) != null) {
                    System.out.println(linea);
                }
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        // Crear instancia de LanzadorVocales y lanzar el contador pasándole los parámetros
        LanzadorVocales l = new LanzadorVocales();
        l.lanzarContador("entrada.txt", "salida.txt");
    }
}