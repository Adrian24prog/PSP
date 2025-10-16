package EjercicioTarea1;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

public class CreadorProcesos {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String respuesta;

        // Pedimos al usuario si quiere crear un proceso hijo con validación
        do {
            System.out.println("¿Quieres que el padre espere a que el hijo termine su ejecución? (si/no): ");
            respuesta = teclado.nextLine().trim().toLowerCase();
        } while (!respuesta.equals("si") && !respuesta.equals("no"));

        // Cerramos el scanner
        teclado.close();

        // Llamamos a la función para crear el proceso
        crearProceso(respuesta);
    }

    // Función que crea un proceso hijo y maneja su ejecución
    public static void crearProceso(String respuesta) {
        // Creamos una matriz con los comandos a ejecutar
        String[][] comandos = { 
            { "java", "-cp", "bin", "EjercicioTarea1.ProcesoHijo" }, 
            { "notepad.exe" },
            { "calc.exe" },
        };
        

        // Seleccionamos un comando aleatoriamente
        Random random = new Random();
        int numComando = random.nextInt(comandos.length);
        String[] comandoSeleccionado = comandos[numComando];

        try {
            // Creamos el proceso
            ProcessBuilder pb = new ProcessBuilder(comandoSeleccionado);
            // Unir salida de error y estándar
            pb.redirectErrorStream(true);
            // Iniciamos el proceso hijo
            Process proceso = pb.start();

            if (respuesta.equals("si")) {
                // El padre espera a que el hijo termine
                int codigoSalida = proceso.waitFor();

                // Si el comando es el del proceso hijo que he creado, leemos su salida
                if (numComando == 0) {
                    // Leemos la salida del proceso hijo
                    BufferedReader stdout = new BufferedReader(new InputStreamReader(proceso.getInputStream(), "UTF-8"));
                    String linea;
                    // Mostramos la salida del proceso hijo
                    while ((linea = stdout.readLine()) != null) {
                        System.out.println(linea);
                    }
                }
                // Mostramos el código de salida del proceso hijo
                System.out.println("El proceso hijo terminó con código: " + codigoSalida);

            } else {
                // El padre no espera al hijo y termina su ejecución
                System.out.println("El padre no ha esperado al hijo y termina su ejecución.");
            }

        } catch (IOException e) {
            System.err.println("Error al ejecutar el proceso hijo: " + e.getMessage());
        } catch (InterruptedException e) {
            System.err.println("El proceso padre fue interrumpido mientras esperaba al hijo.");
        } catch (Exception e) {
            System.err.println("Se ha producido un error inesperado: " + e.getMessage());
        }
    }
}